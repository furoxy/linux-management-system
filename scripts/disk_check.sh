#!/bin/bash
clear
echo "==========================================="
echo "          磁盘资源巡检工具                 "
echo "==========================================="
echo "[1/2] 正在查看磁盘分区使用情况..."
df -h | grep -E '^Filesystem|/dev/'

echo ""
echo "[2/2] 正在扫描当前目录下最大的 5 个项目..."
du -ah . | sort -rh | head -n 5

echo ""
echo "巡检任务已完成。"