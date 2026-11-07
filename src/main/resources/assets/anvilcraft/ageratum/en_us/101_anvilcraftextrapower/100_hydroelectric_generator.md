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

- The Hydroelectric Generator is a device that generates energy from changes in flowing water levels, and works best where the water drop is obvious.

# Crafting

<recipe id="anvilcraftextrapower:hydroelectric_generator"/>

# Function

## How It Works

Every tick the Hydroelectric Generator samples the fluid level and fluid state of the **8 blocks in the horizontal 3x3 ring** around itself, and compares them with the previous tick.

- Each power cycle is **40 ticks (2 seconds)**; the output is settled once at the end of the cycle.
- Power is produced only when there is **flowing fluid** nearby (not a source block) and the direction check is valid.
- The greater the change in fluid level and the more flowing faces there are, the higher the output.

## Computing the Output

The output of a single cycle consists of the following:

- **Flowing faces**: the 3x3 ring is divided into **four faces** (north, east, south, west), each containing 3 sample cells. If a face contains flowing fluid it counts as 1 valid flowing face.
- **Fluid level change**: the sum of the absolute fluid level changes of all sample cells within the cycle.
- The base formula is: `output = flowing faces × power per flowing face + fluid level change × level change coefficient`
- All of the above coefficients can be adjusted in the config file.

## Conduit Boost

When the Hydroelectric Generator is within range of an active conduit, its output receives a multiplier. The multiplier depends on the number of frames of the conduit.

- The exact multipliers can all be adjusted in the config file.

## Notes

- The Hydroelectric Generator needs **flowing water** (or the corresponding fluid) to work; still water cannot produce continuously changing fluid levels.
- If the flow direction is chaotic (for example opposing currents), the direction check fails and generation stops.
