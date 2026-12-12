---
navigation:
  title: "§3Enchantment Generator"
  icon: "anvilcraftextrapower:enchanted_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:enchanted_generator
---

# Enchantment Generator

- The Enchantment Generator is a generator powered by enchanted books.

> (Adopted from AnvilCraft: Pigs Plus)

<item id="anvilcraftextrapower:enchanted_generator"/>

# Crafting

<recipe id="anvilcraftextrapower:enchanted_generator"/>

# Function

## Normal Mode

- Searches for enchanted books on <ref item="minecraft:chiseled_bookshelf"/> blocks within a 3x3x3 area centered on itself.
- Each enchantment level provides 2kW of energy.
- Maximum output: 1024kW.
- Does not consume enchanted books.

<structure id="../../structures/enchanted_generator.nbt"/>

## Overclock Mode

In *Normal Mode*, when the energy the enchantments can provide exceeds the normal maximum output by 100kW (that is, reaches 1124kW), it enters *Overclock Mode*.

- Each enchantment level provides 16kW of energy (8 times Normal Mode).
- Maximum output: 32768kW.
- Consumes enchanted books; the interval between consumptions is inversely proportional to the output, reaching 10s at maximum output.
