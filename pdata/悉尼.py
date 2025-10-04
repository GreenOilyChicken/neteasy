#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
悉尼城市数据爬取和数据库插入脚本
从HTML文件中提取悉尼所有城市名称并插入到MySQL数据库
"""

import re
import mysql.connector
from mysql.connector import Error
import logging

# 配置日志
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger(__name__)

def extract_cities_from_html(html_file_path):
    """
    从HTML文件中提取城市名称
    
    Args:
        html_file_path (str): HTML文件路径
        
    Returns:
        list: 城市名称列表
    """
    try:
        with open(html_file_path, 'r', encoding='utf-8') as file:
            html_content = file.read()
        
        # 使用正则表达式提取城市名称
        # 匹配 <div class=" css-xxx-option" id="react-select-2-option-X" tabindex="-1">\n    城市名\n  </div>
        pattern = r'<div class="[^"]*option"[^>]*>\s*\n\s*([^<\n]+)\s*\n\s*</div>'
        cities = re.findall(pattern, html_content)
        
        # 清理城市名称，去除前后空格和换行符
        cities = [city.strip() for city in cities if city.strip()]
        
        logger.info(f"成功提取 {len(cities)} 个城市名称")
        return cities
        
    except Exception as e:
        logger.error(f"读取HTML文件时出错: {e}")
        return []

def connect_to_database():
    """
    连接到MySQL数据库
    
    Returns:
        mysql.connector.connection: 数据库连接对象
    """
    try:
        connection = mysql.connector.connect(
            host='localhost',
            database='net_easy',
            user='root',
            password='123456',
            charset='utf8mb4',
            collation='utf8mb4_unicode_ci'
        )
        
        if connection.is_connected():
            logger.info("成功连接到MySQL数据库")
            return connection
            
    except Error as e:
        logger.error(f"连接数据库时出错: {e}")
        return None

def insert_cities_to_database(connection, cities):
    """
    将城市数据插入到数据库
    
    Args:
        connection: 数据库连接对象
        cities (list): 城市名称列表
        
    Returns:
        bool: 插入是否成功
    """
    if not connection or not cities:
        return False
    
    try:
        cursor = connection.cursor()
        
        # 检查表是否存在，如果不存在则创建
        create_table_sql = """
        CREATE TABLE IF NOT EXISTS sydney_suburb (
            id INT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            is_active TINYINT(1) DEFAULT 1,
            create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
            INDEX idx_name (name)
        ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
        """
        cursor.execute(create_table_sql)
        logger.info("表 sydney_suburb 已准备就绪")
        
        # 清空现有数据（可选）
        cursor.execute("DELETE FROM sydney_suburb")
        logger.info("已清空现有数据")
        
        # 准备插入语句
        insert_sql = """
        INSERT INTO sydney_suburb (name, is_active) 
        VALUES (%s, %s)
        """
        
        # 批量插入数据
        data_to_insert = [(city, 1) for city in cities]
        cursor.executemany(insert_sql, data_to_insert)
        
        # 提交事务
        connection.commit()
        
        logger.info(f"成功插入 {len(cities)} 条城市记录到数据库")
        return True
        
    except Error as e:
        logger.error(f"插入数据时出错: {e}")
        if connection:
            connection.rollback()
        return False
    finally:
        if 'cursor' in locals():
            cursor.close()

def verify_data(connection):
    """
    验证插入的数据
    
    Args:
        connection: 数据库连接对象
    """
    try:
        cursor = connection.cursor()
        cursor.execute("SELECT COUNT(*) FROM sydney_suburb")
        count = cursor.fetchone()[0]
        logger.info(f"数据库中总共有 {count} 条城市记录")
        
        # 显示前10条记录
        cursor.execute("SELECT id, name FROM sydney_suburb ORDER BY id LIMIT 10")
        records = cursor.fetchall()
        logger.info("前10条记录:")
        for record in records:
            logger.info(f"  ID: {record[0]}, 城市: {record[1]}")
            
    except Error as e:
        logger.error(f"验证数据时出错: {e}")
    finally:
        if 'cursor' in locals():
            cursor.close()

def main():
    """
    主函数
    """
    logger.info("开始处理悉尼城市数据...")
    
    # 1. 从HTML文件提取城市名称
    html_file = "悉尼.html"
    cities = extract_cities_from_html(html_file)
    
    if not cities:
        logger.error("未能提取到城市数据，程序退出")
        return
    
    # 2. 连接数据库
    connection = connect_to_database()
    if not connection:
        logger.error("无法连接到数据库，程序退出")
        return
    
    try:
        # 3. 插入数据到数据库
        success = insert_cities_to_database(connection, cities)
        
        if success:
            # 4. 验证数据
            verify_data(connection)
            logger.info("数据处理完成！")
        else:
            logger.error("数据插入失败")
            
    finally:
        # 5. 关闭数据库连接
        if connection.is_connected():
            connection.close()
            logger.info("数据库连接已关闭")

if __name__ == "__main__":
    main()
