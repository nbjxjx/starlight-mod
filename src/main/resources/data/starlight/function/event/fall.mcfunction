summon minecraft:marker ~ ~ ~ {Tags:["sl_star"]}
spreadplayers ~ ~ 0 20 false @e[type=minecraft:marker,tag=sl_star]
execute at @e[type=minecraft:marker,tag=sl_star] run function starlight:event/land
kill @e[type=minecraft:marker,tag=sl_star]
title @s actionbar {text:"一颗流星落在附近！",color:"aqua"}
