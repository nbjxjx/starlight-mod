advancement revoke @s only starlight:use/key
give @s starlight:star_key
execute if dimension starlight:grove run return run function starlight:travel/back
execute if dimension minecraft:overworld run return run function starlight:travel/go
title @s actionbar "钥石只能在主世界或星辉界使用"
