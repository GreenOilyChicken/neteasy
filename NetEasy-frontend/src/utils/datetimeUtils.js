/**
 * datetimeUtils.js
 * 日期和时间工具函数
 */

/**
 * 获取当前日期
 * @returns {string} 格式化的日期字符串
 */
function getCurrentDate() {
	const now = new Date();
	const year = now.getFullYear();
	const month = now.getMonth() + 1;
	const day = now.getDate();

	return `${year}年${month}月${day}日`;
}

/**
* 获取当前时间，格式为 HH:mm:ss
* @returns {string} 格式化的时间字符串
*/
function getCurrentTime() {
	const now = new Date();
	const hours = String(now.getHours()).padStart(2, '0');
	const minutes = String(now.getMinutes()).padStart(2, '0');
	const seconds = String(now.getSeconds()).padStart(2, '0');

	return `${hours}:${minutes}:${seconds}`;
}

import calendar from 'js-calendar-converter';

/**
 * 获取当前农历日期
 * @returns {string} 农历日期字符串
 */
function getCurrentLunarDate() {
	let lunar = calendar.solar2lunar();
	return `农历${lunar.IMonthCn}${lunar.IDayCn}日 ${lunar.Animal}年`;
}

/**
 * 计算距离下一个公历新年（1月1日）还有多少天
 * @returns {number} 距离新年的天数
 */
function getDaysUntilNewYear() {
	const today = new Date();
	const currentYear = today.getFullYear();
	let newYear = new Date(currentYear + 1, 0, 1); // 下一年的1月1日

	// 如果今天就是12月31日之后，newYear 就是明年的1月1日
	// 如果已经是1月1日，则当年新年已过，计算到下一年
	if (today >= newYear) {
			newYear = new Date(currentYear + 1, 0, 1);
	}

	const diffTime = newYear - today;
	const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24)); // 向上取整，表示“还剩几天”

	return diffDays;
}

/**
 * 计算距离下一个农历春节还有多少天
 * @returns {number} 距离春节的天数
 */
function getDaysUntilSpringFestival() {
	const today = new Date();
	const currentYear = today.getFullYear();

	// 春节是农历正月初一，我们尝试计算今年和明年的春节
	let springFestival = null;

	// 检查今年的春节是否已经过去
	try {
			const lunarThisYear = calendar.lunar2solar(currentYear, 1, 1); // 农历转公历：年, 月, 日
			if (lunarThisYear) {
					springFestival = new Date(lunarThisYear.cYear, lunarThisYear.cMonth - 1, lunarThisYear.cDay);
			}
		} catch (e) {
			// 忽略错误
	}

	// 如果今年春节已过，则计算明年的春节
	if (!springFestival || today > springFestival) {
			try {
					const lunarNextYear = calendar.lunar2solar(currentYear + 1, 1, 1);
					springFestival = new Date(lunarNextYear.cYear, lunarNextYear.cMonth - 1, lunarNextYear.cDay);
			} catch (e) {
					console.error("无法获取明年春节日期", e);
					return -1; // 错误时返回 -1
			}
	}

	const diffTime = springFestival - today;
	const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));

	return diffDays;
}

/**
 * 将时间戳或日期字符串转换为友好时间格式
 * - 刚刚 (< 1分钟)
 * - X分钟前 (1分钟 ~ 59分钟)
 * - X小时前 (1小时 ~ 23小时)
 * - 超过24小时：返回 YYYY-MM-DD 格式（可自定义）
 *
 * @param {string|number|Date} time - 时间戳、日期字符串或 Date 对象
 * @param {Object} options - 可选配置
 * @param {string} options.dateFormat - 超过24小时时的日期格式，默认 'YYYY-MM-DD'
 * @returns {string}
 */
function formatTimeAgo(time, options = {}) {
	const { 
			dateFormat = 'YYYY-MM-DD'
	} = options;

	// 转换为时间戳（毫秒）
	const date = new Date(time);
	if (isNaN(date.getTime())) {
			return '无效时间';
	}
	const now = new Date();
	const diffMs = now - date; // 毫秒差
	const diffSeconds = Math.floor(diffMs / 1000);
	const diffMinutes = Math.floor(diffSeconds / 60);
	const diffHours = Math.floor(diffMinutes / 60);

	// 小于1分钟：刚刚
	if (diffSeconds < 60) {
			return '刚刚';
	}

	// 小于1小时：X分钟前
	if (diffMinutes < 60) {
			return `${diffMinutes}分钟前`;
	}

	// 小于24小时：X小时前
	if (diffHours < 24) {
			return `${diffHours}小时前`;
	}

	// 超过24小时：返回指定格式的日期
	const year = date.getFullYear();
	const month = String(date.getMonth() + 1).padStart(2, '0');
	const day = String(date.getDate()).padStart(2, '0');

	// 简单的日期格式化
	if (dateFormat === 'MM-DD') {
			return `${month}月${day}日`;
	} else if (dateFormat === 'YYYY/MM/DD') {
			return `${year}/${month}/${day}`;
	} else {
			return `${year}-${month}-${day}`;
	}
}

/**
 * 计算从过去某个时间到现在的天数
 * @param {Date|string|number} pastTime - 过去的时间（Date对象、ISO字符串、时间戳等）
 * @returns {number} 相差的天数（向下取整，只看完整天数）
 */
function daysSince(pastTime) {
  const past = new Date(pastTime);
  
  // 检查是否为有效日期
  if (isNaN(past.getTime())) {
    throw new Error('Invalid date provided');
  }

  const now = new Date();
  
  // 计算时间差（毫秒）
  const diffInMs = now - past;
  
  // 转换为天数，并向下取整
  const diffInDays = Math.floor(diffInMs / (1000 * 60 * 60 * 24));
  
  return diffInDays;
}

export { getCurrentDate, getCurrentTime, getCurrentLunarDate, getDaysUntilNewYear, getDaysUntilSpringFestival, formatTimeAgo, daysSince };