schedule function starlight:tick 1s
execute as @a at @s if biome ~ ~ ~ starlight:river if block ~ ~ ~ minecraft:water run effect give @s minecraft:dolphins_grace 3 0 true
execute at @e[tag=sl_boss] run particle minecraft:witch ~ ~2 ~ 0.6 1 0.6 0 20
execute at @e[tag=sl_boss] run effect give @a[distance=..10] minecraft:glowing 2 0 true
execute as @a if items entity @s armor.feet starlight:star_boots run effect give @s minecraft:jump_boost 2 1 true
execute as @a if items entity @s armor.feet starlight:star_boots run effect give @s minecraft:slow_falling 2 0 true
execute as @a if items entity @s armor.head starlight:straw_hat run effect give @s minecraft:water_breathing 3 0 true
