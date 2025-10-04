#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
从 `车辆型号` 文件中提取品牌与车型映射。
文件格式为：JSON.parse('...有效JSON...')
输出：
- car_models.csv: brand,model 两列
- 终端打印品牌数与车型总数
"""

import re
import json
import csv
import logging
from collections import defaultdict

logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
logger = logging.getLogger(__name__)

INPUT_PATH = "车辆型号"
OUTPUT_MODELS_CSV = "car_models.csv"


def load_json_from_wrapper(path: str) -> dict:
    with open(path, 'r', encoding='utf-8') as f:
        content = f.read()
    m = re.search(r"JSON\.parse\('(.*)'\)", content, re.S)
    if not m:
        raise ValueError("未找到 JSON.parse('...') 结构")
    raw_json = m.group(1)
    # 清洗非标准的 JS 转义（如 \'），以便符合 JSON 规范
    raw_json = raw_json.replace("\\'", "'")
    data = json.loads(raw_json)
    return data


def extract_brand_models(data: dict) -> dict:
    # 主要结构位于 data['zn']['ar']：品牌->车型列表
    zn = data.get('zn', {})
    brand_to_models = zn.get('ar', {})
    # 规范化：去重、去空
    normalized = {}
    for brand, models in brand_to_models.items():
        unique_models = []
        seen = set()
        for m in models or []:
            name = (m or '').strip()
            if not name or name in seen:
                continue
            seen.add(name)
            unique_models.append(name)
        normalized[brand.strip()] = unique_models
    return normalized


def save_models_csv(brand_models: dict, csv_path: str) -> int:
    total_rows = 0
    with open(csv_path, 'w', newline='', encoding='utf-8') as f:
        writer = csv.writer(f)
        writer.writerow(["brand", "model"])
        for brand, models in brand_models.items():
            if not models:
                writer.writerow([brand, ""])  # 没有车型也记录品牌一行
                total_rows += 1
            else:
                for model in models:
                    writer.writerow([brand, model])
                    total_rows += 1
    return total_rows


def main():
    logger.info("开始解析 车辆型号 ...")
    data = load_json_from_wrapper(INPUT_PATH)
    brand_models = extract_brand_models(data)
    brand_count = len(brand_models)
    row_count = save_models_csv(brand_models, OUTPUT_MODELS_CSV)
    # 统计车型总数
    model_count = sum(len(v) if v else 1 for v in brand_models.values())
    logger.info(f"品牌数: {brand_count}，车型行数(含无车型品牌占1行): {model_count}")
    logger.info(f"已导出: {OUTPUT_MODELS_CSV} (共 {row_count} 行)")


if __name__ == "__main__":
    main()
