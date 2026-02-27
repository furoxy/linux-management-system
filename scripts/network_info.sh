#!/bin/bash
clear
echo "==========================================="
echo "          网络状态监控工具                 "
echo "==========================================="

echo "本地 IP 地址列表:"
ip addr show | grep -w inet | awk '{print $2}'

echo ""
echo "正在测试公网连通性 (Ping 8.8.8.8)..."
ping -c 3 8.8.8.8 > /dev/null
if [ $? -eq 0 ]; then
    echo "状态: 网络连接正常"
else
    echo "状态: 无法访问公网"
fi

echo ""
echo "当前监听的 TCP 端口:"
ss -ntulp | grep LISTEN