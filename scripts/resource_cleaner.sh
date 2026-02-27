#!/bin/bash
# TITLE: 资源负载自动优化
MEM_THRESHOLD=80 # 内存触发阈值

# 获取当前内存使用率百分比
MEM_USAGE=$(free | grep Mem | awk '{print $3/$2 * 100.0}' | cut -d. -f1)

echo "当前内存占用: $MEM_USAGE%"

if [ "$MEM_USAGE" -gt "$MEM_THRESHOLD" ]; then
    echo "内存占用超过 $MEM_THRESHOLD%，正在清理系统缓存..."
    sudo sync; echo 3 | sudo tee /proc/sys/vm/drop_caches
    echo "缓存清理完成。"
else
    echo "内存负载在安全范围内。"
fi

echo "正在清理 /tmp 目录下超过 7 天的临时文件..."
sudo find /tmp -type f -atime +7 -delete
echo "清理完毕。"