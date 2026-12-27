advancement revoke @s only starlight:use/sigil
execute unless dimension starlight:grove run return run function starlight:boss/refund
execute if entity @e[tag=sl_boss,distance=..128] run return run function starlight:boss/refund
execute at @s run function starlight:boss/summon
