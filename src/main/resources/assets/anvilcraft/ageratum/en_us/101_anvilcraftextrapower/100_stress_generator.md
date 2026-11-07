---
navigation:
  title: "§3Stress Generator"
  icon: "anvilcraftextrapower:stress_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:stress_generator
---

# Stress Generator

<item id="anvilcraftextrapower:stress_generator"/>

- The Stress Generator is a device that works together with **Create**: by default it is a **generator** that converts Create's **stress (SU)** into this mod's **power (kW)**.
- After being struck by an anvil it turns into an **electric motor**, consuming power in order to provide stress to the kinetic network.

# Crafting

<recipe id="anvilcraftextrapower:stress_generator"/>

# Function

## Stress-Power Coefficient

**Right-click and hold** on the block (or simply scroll the mouse wheel) to open Create's slider and adjust the **Stress-Power Coefficient**.

- The coefficient is the conversion factor between kinetic (stress) and power, and it behaves differently in the two modes — see below.
- The default range is **1 ~ 256** and a newly placed block defaults to **1**; both can be adjusted in the config file.

## Comparing the Two Modes

| Item | Generator Mode (default) | Electric Motor Mode (after being struck by an anvil) |
|-------|---------|---------|
| Prerequisite | Must be **connected to Create's kinetic network**, driven by external power such as windmills, water wheels, or steam engines | Only provides rotation and stress to the kinetic network when its **power grid is supplying power normally** |
| Rotation Speed | Determined by the kinetic network | Fixed at **32RPM** (adjustable in the config file) |
| Stress | `1 RPM consumes Stress-Power Coefficient × 4 SU` (the 4 is adjustable in the config file) | `Stress-Power Coefficient × 64 SU` (adjustable in the config file) |
| Power | `consumed stress ÷ stress consumed per kW generated` (64 SU per 1 kW by default, adjustable in the config file) | `Stress-Power Coefficient × 1 kW` (adjustable in the config file; by default **power consumption equals the coefficient**) |
| Special Case | When the kinetic network is **stress overloaded**, the rotation speed drops to zero and it neither consumes stress nor generates power | When the power grid is not working the motor does not turn, but it still counts toward the grid's power consumption, ~~pure resistor I guess~~ |

- The higher the rotation speed and the larger the coefficient, the more stress it consumes and the more power it generates.

## Notes

- This block is **Create integration** content: without Create installed the block still appears in the creative inventory, but it **cannot be placed**; attempting to place it or right-click it will prompt you to install Create.
