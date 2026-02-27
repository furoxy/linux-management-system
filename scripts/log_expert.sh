#!/bin/bash
# TITLE: 异常日志关键字提取
LOG_PATH="/var/log/syslog" # 某些系统可能是 /var/log/messages
TEMP_LOG="/tmp/error_scan.log"

echo "--- 正在从 $LOG_PATH 提取异常信息 ---"
sudo grep -Ei "error|failed|critical" $LOG_PATH | tail -n 50 > $TEMP_LOG

if [ -s $TEMP_LOG ]; then
    echo "发现以下异常统计 (次数 : 错误内容):"
    cat $TEMP_LOG | awk '{print $5, $6}' | sort | uniq -c | sort -nr | head -n 10
else
    echo "未发现明显的系统错误日志。"
fi