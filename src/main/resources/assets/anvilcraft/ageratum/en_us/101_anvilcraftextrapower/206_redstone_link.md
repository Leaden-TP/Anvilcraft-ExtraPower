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

- The Redstone Link is a wireless redstone signal transmission device with three color modes, capable of cross-dimensional, point-to-point, or range-limited signal relaying.
- Enjoy the lightness of wireless

# Crafting

<recipe id="anvilcraftextrapower:redstone_link"/>

# Function

## The Two Modes

The Redstone Link has a **Transmitting** mode and a **Receiving** mode, switched with **sneak + empty hand + right-click**:

| Mode       | Behavior |
|----------|------|
| Transmitting (default) | Reads the redstone signal strength around itself (from adjacent blocks that are powered) and broadcasts it to the network |
| Receiving     | Receives the matching transmitter's signal from the network and outputs a redstone signal to adjacent blocks like a traditional redstone repeater |

## The Three Color Modes

Switch colors with **sneak + empty hand + scroll wheel**; the color determines the range and manner of transmission:

| Color     | Range | Description |
|--------|------|------|
| Red (Global) | **Cross-dimensional, no distance limit** | Any red link in transmitting mode can be received by a red receiver in any dimension |
| Yellow (128 blocks) | Same dimension, distance **no more than 128 blocks** | Cannot connect beyond that range |
| Blue (Bound) | Ignores color, distance, and dimension | This is a **special locked mode** that cannot be switched to with the scroll wheel. When a <ref item="anvilcraftextrapower:redstone_link"/> item that has recorded a target position is placed, the block automatically becomes blue mode and **communicates only with the receiver at the recorded position**. Blue mode does not support item markers |

## Item Markers

In transmitting mode, you can **hold any item** (other than the Redstone Link itself) and **right-click** the Redstone Link; that item is then recorded as the "item marker".

- Only a transmitter and receiver with **the same marker** can communicate with each other (except in blue mode).
- **Right-clicking with an empty hand** clears the current marker.
- Blue mode does not support markers; attempting to set one shows a message.

## Item Binding (for Blue Mode)

Hold a <ref item="anvilcraftextrapower:redstone_link"/> item and **right-click** a Redstone Link that is **in receiving mode** to record that position (dimension + coordinates) onto the item (the item gains an enchantment glint).

- Afterwards, a Redstone Link placed while carrying that item automatically becomes blue mode and binds to the previously recorded position.

## Signal Strength Transmission

- The transmitter reads the redstone signal strength (0 ~ 15) emitted by its adjacent blocks (including the one below) and broadcasts it to matching receivers.
- A receiver continuously takes the **maximum signal strength** among the matching transmitters and uses it to power itself and the redstone lines of adjacent blocks.
- The receiver block itself also lights up to indicate whether it currently has a signal.

## Notes

- The transmitter and receiver must have matching colors (red is global, yellow requires the same dimension and a distance ≤ 128), and the marker items must be exactly the same (NBT included) in order to establish a connection.
- A blue transmitter can only communicate with the receiver at its bound position, and does not check color or markers.
- When the chunk containing a transmitter is unloaded or the transmitter is broken, it is automatically removed from the network registry to avoid stale interference.
