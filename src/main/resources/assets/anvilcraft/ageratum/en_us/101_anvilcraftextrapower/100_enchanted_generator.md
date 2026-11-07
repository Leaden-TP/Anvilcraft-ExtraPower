---
navigation:
  title: "§3Enchantment Generator"
  icon: "anvilcraftextrapower:enchanted_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:enchanted_generator
---

# Enchantment Generator
- The Enchantment Generator is a power generator that produces energy from enchanted books
- (Adopted from AnvilCraft: Pigs Plus)
<item id="anvilcraftextrapower:enchanted_generator"/>

# Crafting

<recipe id="anvilcraftextrapower:enchanted_generator"/>

# Function

- Working area: a 3x3x3 volume centered on itself
- Detects the enchanted books on <ref item="minecraft:chiseled_bookshelf"/> within the working area

## Normal Mode

- Each enchantment level provides 2kW of energy
- Maximum output: 1024kW
- Does not consume enchanted books

## Overclock Mode

In *Normal Mode*, once the energy the enchanted books can provide exceeds the normal maximum output by 100kW — that is, reaches 1124kW — it enters *Overclock Mode*

- Each enchantment level provides 16kW of energy (8 times Normal Mode)
- Maximum output: 32768kW
- Consumes the enchanted books; the consumption interval is inversely proportional to the output, reaching 10s at maximum output
