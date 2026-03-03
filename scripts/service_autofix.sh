#!/bin/bash
# TITLE: 核心服务自愈监控
SERVICE="cron" # 实习演示建议用cron，因为安全且必有
LOG_FILE="/tmp/service_fix.log"

echo "--- 正在检查服务状态: $SERVICE ---"
if ! systemctl is-active --quiet $SERVICE; then
    echo "$(date): 发现 $SERVICE 停止，正在尝试自愈..." >> $LOG_FILE
    sudo systemctl restart $SERVICE
    if [ $? -eq 0 ]; then
        echo "自愈成功！服务已重新启动。"
    else
        echo "自愈失败，请人工介入检查。"
    fi
else
    echo "服务运行正常，无需干预。"
fi

