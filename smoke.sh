#!/bin/sh
# 启动一次专用服务器，跑几条命令，检查加载错误
mkdir -p run
echo eula=true > run/eula.txt
(
  i=0
  while [ $i -lt 120 ] && ! grep -v 'server.properties' server.log | grep -nE '/ERROR\]|/FATAL\]|Unknown or incomplete|Incorrect argument|Feature order cycle'
