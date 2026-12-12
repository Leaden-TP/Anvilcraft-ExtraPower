---
navigation:
  title: "§cRedstone Link"
  icon: "anvilcraftextrapower:redstone_link"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:redstone_link
---

# Redstone Link

<item id="anvilcraftextrapower:redstone_link"/>

- The Redstone Link is a wireless redstone signal transmission device that supports cross-dimensional, point-to-point, or range-limited signal relaying.

> Enjoy the lightness of wireless

# Crafting

<recipe id="anvilcraftextrapower:redstone_link"/>

# The Two Modes

The <ref item="anvilcraftextrapower:redstone_link"/> has a **Transmitting** mode and a **Receiving** mode, switched with **sneak + empty hand + right-click**.

In Transmitting mode, it reads the strongest redstone signal from the six adjacent blocks and sends it to matching receivers.

## Signal Markers

- **Hold any item other than the Redstone Link itself** and **right-click** the Redstone Link to set that item as its "signal marker".
- Only a transmitter and receiver with the **same marker** can communicate with each other (NBT is ignored).
- **Right-click with an empty hand** to clear the current marker.

# The Three Color Modes

Switch colors with **sneak + empty hand + scroll wheel**. **The default color is yellow**.

| Color | Range | Description |
|--------|---------------------|--------------------|
| Red (Global) | **Cross-dimensional, no distance limit** | Any red receiver in any dimension can receive it |
| Yellow (Range) | Same dimension, distance **≤ 128 blocks** | **Default color**; the connection breaks beyond that distance |
| Blue (Bound) | Ignores color, distance, and dimension | **Special locked mode; cannot be switched to with the scroll wheel** |

- The scroll wheel only switches between **Red ↔ Yellow**; Blue can only be obtained by placing a Redstone Link that is already bound to a receiver.

## Long-range Binding (Blue Mode)

- Hold a <ref item="anvilcraftextrapower:redstone_link"/> item and **right-click** a <ref item="anvilcraftextrapower:redstone_link"/> **in Receiving mode** to bind that receiver to the item.
- Afterwards, a Redstone Link placed while carrying that item will only send signals to the bound receiver.
