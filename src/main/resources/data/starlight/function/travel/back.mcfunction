effect give @s minecraft:resistance 8 4 true
effect give @s minecraft:slow_falling 8 0 true
execute in minecraft:overworld run spreadplayers ~ ~ 0 48 false @s
execute at @s run playsound minecraft:block.portal.travel player @s ~ ~ ~ 0.4 1.6
