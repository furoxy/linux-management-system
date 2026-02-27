#!/bin/bash
# TITLE: 系统安全合规审计
echo "=== 正在进行安全扫描 ==="

echo "1. 正在分析暴力破解风险 (最近5条失败登录):"
lastb -n 5 || echo "无登录失败记录"

echo -e "\n2. 正在检查监听高危端口 (22, 80, 443之外):"
ss -ntulp | grep LISTEN | grep -vE ':22|:80|:443'

echo -e "\n3. 检查具有超级用户权限的非root账号:"
awk -F: '$3 == 0 && $1 != "root" {print $1}' /etc/passwd
if [ $? -eq 0 ]; then echo "检查完毕。"; fi