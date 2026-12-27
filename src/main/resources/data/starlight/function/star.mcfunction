schedule function starlight:star 30s
execute as @a at @s if dimension starlight:grove if predicate starlight:star_chance run function starlight:event/fall
