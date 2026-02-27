    #!/bin/bash
clear
# 这里以 cron 服务为例，它是大多数 Linux 都有的定时任务服务，重启比较安全
SERVICE_NAME="cron"

echo "==========================================="
echo "          服务管理器: $SERVICE_NAME"
echo "==========================================="

echo "正在尝试重启 $SERVICE_NAME 服务..."
sudo systemctl restart $SERVICE_NAME

if [ $? -eq 0 ]; then
    echo "重启命令发送成功。"
    echo "当前服务状态:"
    systemctl status $SERVICE_NAME | grep "Active:"
else
    echo "错误: 重启失败，请检查是否具有 sudo 权限。"
fi