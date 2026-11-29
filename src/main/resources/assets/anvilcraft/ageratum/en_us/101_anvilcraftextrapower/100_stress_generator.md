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

- The Stress Generator is a device that integrates with **Create**, converting between Create's **stress (SU)** and AnvilCraft's **power (kW)**.

# Crafting

<recipe id="anvilcraftextrapower:stress_generator"/>

# Mechanics

- It starts as a generator, converting stress into power.
- When struck by an anvil, it becomes an electric motor that converts power into stress.

## Generator Mode

- **Right-click and hold** on the block (or simply scroll the mouse wheel) to open Create's slider and adjust the **Stress-Power Coefficient** between **1** and **256**.
- Stress consumption is proportional to the **Stress-Power Coefficient** and **rotation speed**.
- Every 64 SU of stress is converted into 1kW of power.

## Motor Mode

- **Right-click and hold** on the block (or simply scroll the mouse wheel) to open Create's slider and adjust the **Stress-Power Coefficient** between **1** and **256**.
- Power consumption is proportional to the **Stress-Power Coefficient**.
- Every 1kW of power is converted into 64 SU of stress.
- The output rotation speed is fixed at **32 RPM**.
