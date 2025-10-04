#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
车辆品牌数据提取与入库
解析 `车辆品牌.html` 中的品牌名称，插入到 MySQL 数据库表 `car_brand`。
"""

import re
import logging
import mysql.connector
from mysql.connector import Error

logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger(__name__)

def extract_brands_from_html(html_file_path: str) -> list:
    """从 HTML 中提取品牌名称列表。"""
    try:
        with open(html_file_path, 'r', encoding='utf-8') as f:
            html = f.read()
        # 适配当前文件结构：
        # <div class="css-yt9ioa-option" ...>\n    Brand\n  </div>
        pattern = r'<div class="[^"]*option"[^>]*>\s*\n\s*([^<\n]+)\s*\n\s*</div>'
        brands = re.findall(pattern, html)
        brands = [b.strip() for b in brands if b and b.strip()]
        # 去重保持顺序
        seen = set()
        unique_brands = []
        for b in brands:
            if b not in seen:
                seen.add(b)
                unique_brands.append(b)
        logger.info(f"成功提取 {len(unique_brands)} 个品牌")
        return unique_brands
    except Exception as e:
        logger.error(f"读取/解析HTML失败: {e}")
        return []

def connect_db():
    try:
        conn = mysql.connector.connect(
            host='localhost',
            database='net_easy',
            user='root',
            password='123456',
            charset='utf8mb4',
            collation='utf8mb4_unicode_ci'
        )
        if conn.is_connected():
            logger.info("已连接MySQL")
            return conn
    except Error as e:
        logger.error(f"数据库连接失败: {e}")
        return None

def ensure_table(cursor):
    cursor.execute(
        """
        CREATE TABLE IF NOT EXISTS car_brand (
            id INT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            is_active TINYINT(1) DEFAULT 1,
            create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
            INDEX idx_name (name)
        ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
        """
    )
    logger.info("表 car_brand 已准备就绪")

def insert_brands(conn, brands: list) -> bool:
    if not conn or not brands:
        return False
    try:
        cursor = conn.cursor()
        ensure_table(cursor)
        # 清空现有数据（如需保留历史可去掉此行）
        cursor.execute("DELETE FROM car_brand")
        logger.info("已清空 car_brand 旧数据")
        insert_sql = "INSERT INTO car_brand (name, is_active) VALUES (%s, %s)"
        data = [(b, 1) for b in brands]
        cursor.executemany(insert_sql, data)
        conn.commit()
        logger.info(f"已插入 {len(brands)} 个品牌")
        return True
    except Error as e:
        logger.error(f"插入失败: {e}")
        conn.rollback()
        return False
    finally:
        if 'cursor' in locals():
            cursor.close()

def verify(conn):
    try:
        cursor = conn.cursor()
        cursor.execute("SELECT COUNT(*) FROM car_brand")
        total = cursor.fetchone()[0]
        logger.info(f"car_brand 总数: {total}")
        cursor.execute("SELECT id, name FROM car_brand ORDER BY id LIMIT 10")
        for row in cursor.fetchall():
            logger.info(f"ID={row[0]} 品牌={row[1]}")
    except Error as e:
        logger.error(f"验证失败: {e}")
    finally:
        if 'cursor' in locals():
            cursor.close()

def main():
    logger.info("开始处理车辆品牌...")
    brands = extract_brands_from_html("车辆品牌.html")
    if not brands:
        logger.error("未提取到任何品牌，程序结束")
        return
    conn = connect_db()
    if not conn:
        logger.error("无法连接数据库，程序结束")
        return
    try:
        if insert_brands(conn, brands):
            verify(conn)
            logger.info("品牌数据处理完成！")
    finally:
        if conn.is_connected():
            conn.close()
            logger.info("数据库连接已关闭")

if __name__ == "__main__":
    main()
