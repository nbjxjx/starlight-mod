#!/bin/sh
# 启动一次专用服务器，跑几条命令，检查加载错误
mkdir -p run
echo eula=true > run/eula.txt
(
  i=0
  while [ $i -lt 120 ] && ! grep -q 'Done (' run/logs/latest.log 2>/dev/null; do sleep 2; i=$((i+1)); done
  echo "execute in starlight:grove run forceload add -32 -32 32 32"
  sleep 25
  echo "execute in starlight:grove run summon starlight:star_sprite 0 150 0"
  echo "execute in starlight:grove run summon starlight:meteor_guardian 4 150 0"
  echo "execute in starlight:grove run place feature starlight:lamp_mushroom 0 160 0"
  echo "execute in starlight:grove run locate biome starlight:river"
  sleep 15
  echo stop
) | timeout 600 ./gradlew runServer --console=plain > server.log 2>&1
cat server.log
grep -q 'Done (' server.log || exit 1
grep -q 'Summoned new' server.log || exit 1
! grep -nE 'ERROR|Exception|Unknown or incomplete|Incorrect argument|Couldn.t |Failed to' server.log
