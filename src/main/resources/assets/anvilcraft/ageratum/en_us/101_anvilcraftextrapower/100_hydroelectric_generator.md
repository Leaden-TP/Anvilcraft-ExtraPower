---
navigation:
  title: "§3Hydroelectric Generator"
  icon: "anvilcraftextrapower:hydroelectric_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:hydroelectric_generator
---

# Hydroelectric Generator

<item id="anvilcraftextrapower:hydroelectric_generator"/>

- The Hydroelectric Generator produces power from changes in the water surface level, and is well suited for environments with a clear drop in the water level.

# Crafting

<recipe id="anvilcraftextrapower:hydroelectric_generator"/>

# Power Generation

## Water Flow Generation

- Not the main energy source.
- Checks the 4 faces directly adjacent to the machine.
- For each face's 3 blocks, if at least 1 is **flowing fluid**, that face provides 4kW of power.

<info>
If there is only one flowing fluid block at the southwest corner, the west and south faces each provide 4kW of power.
</info>

<info>
The Hydroelectric Generator has high inertia; its output changes by only 1kW per second.
</info>

<warning>
If the flow directions on the four faces conflict (both clockwise and counterclockwise within the same cycle), none of the four faces provides power.
</warning>

<structure id="../../structures/hydroelectric_generator_1.nbt"/>

> Generates 4kW under orange glass, 8kW under yellow glass, and 12kW under green glass.

## Fluid Level Difference Generation

- The main energy source.
- Checks the 8 adjacent cells touched by the machine's blades.
- In each cell, the greater the change in fluid height (level), the more power is generated.

<structure id="../../structures/hydroelectric_generator_2.nbt"/>

> This structure uses a piston to change the fluid level, making it alternate between 0 and 7.

<info>
Both generation methods are combined when calculating output; the total is capped at 32kW by default.
</info>

<info>
The maximum output is affected by fluid density: if the fluid is twice as dense as water, the maximum output is also doubled — 64kW.
</info>

## Conduit Boost

- An active <ref item="minecraft:conduit"/> increases the output of <ref item="anvilcraftextrapower:hydroelectric_generator"/> blocks within its range.
- A fully activated <ref item="minecraft:conduit"/> multiplies output by 4 and the maximum output by 2.5.
