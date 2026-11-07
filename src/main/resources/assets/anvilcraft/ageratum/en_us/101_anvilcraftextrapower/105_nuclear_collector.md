---
navigation:
    title: "§6Nuclear Collector"
    icon: "anvilcraftextrapower:nuclear_collector"
    parent: anvilcraft_guideme:nuclear_theme.md
items:
  - anvilcraftextrapower:nuclear_collector
---


# Nuclear Collector

<item id="anvilcraftextrapower:nuclear_collector"/>

- The Nuclear Collector is the core component of the nuclear reactor; it converts the energy produced by the reactor into power.
- It has complex mechanics and a rather large amount of information display, and mishandling it brings great danger.

# Crafting

<recipe id="anvilcraftextrapower:nuclear_collector"/>

# Function

## Nuclear Reactor

- If there are valid <ref item="anvilcraftextrapower:uranium_rod"/> within its 5x5x3 range (that is, the middle part of the <ref item="anvilcraftextrapower:uranium_rod"/> is inside that range), the <ref item="anvilcraftextrapower:uranium_rod"/> are activated to form a nuclear reactor and start producing energy.

## Heat and Cooling

- While running it continuously produces heat. After a while it checks the water upwards starting from itself, and uses the highest water surface directly above as the reference to consume water blocks (or ice) and lower the heat.
- When it overheats it consumes water blocks faster, cooling down more quickly.

## Cooling Reservoir

- When you place the Nuclear Collector it automatically checks the water around it, layer by layer, to see whether the water body is valid.
- When you are holding an <ref item="anvilcraft:anvil_hammer"/>, its power grid indicates the maximum planar water range.
- Connected water that does not exceed that range (measured from directly above the Nuclear Collector) is all treated as valid water (only horizontally limited — vertically it may extend freely).
- If your water body is invalid, the Nuclear Collector's cooling system stops working automatically.
- When a reservoir is successfully built it grants partial heat reduction and lengthens the interval between water consumption.
- If the reservoir is 0, the power output is cut to one third.

## Power, Heat and Cooling Rules

| Item        | Rule |
|-----------|------|
| Heat of a valid Uranium Rod   | Default is 5 |
| Heat of <ref item="anvilcraftextrapower:nuclear_bomb"/> | 5 |
| Total power output      | Depends on how many uranium rods you place; 1500kW per rod by default |
| Nuclear bombs and plutonium blocks     | Can also generate power (the same as uranium rods, but they can be stacked densely), yet their heat cannot be reduced (fixed at 5), ~~I don't think you can handle it (no)~~ |
| Heat produced per check      | The sum of the heat of the uranium rods in one check |
| Cooling value of water     | 1 |
| Cooling value of any ice   | 2 |
| Cooling per check      | The sum of all cooling values multiplied by 5 |

## Abnormal Situations and How to Handle Them

| Message                  | Meaning and Handling |
|---------------------|---------|
| **Too close to another Nuclear Collector**   | Check whether there are other Nuclear Collectors around this one; if so, move them |
| **Overheating! Needs cooling**         | The Nuclear Collector is overheating; breaking it or filling up the heat bar will cause an explosion. Immediately enable the <ref item="anvilcraftextrapower:frost_controller"/> to weaken or disable the <ref item="anvilcraftextrapower:uranium_rod"/>, or remove the <ref item="anvilcraftextrapower:uranium_rod"/>, make sure the cooling system is working, and wait for it to cool down |
| **Invalid water range(Too large!)**     | Your water body is invalid and the Nuclear Collector's cooling system stops working automatically. Make sure that every layer of the reservoir stays within the maximum planar range indicated by the Nuclear Collector |
| **No uranium rods nearby**         | Place <ref item="anvilcraftextrapower:uranium_rod"/> within the 5x5x3 range of the Nuclear Collector so that they form a nuclear reactor |

<warning>
When you break a Nuclear Collector that has already formed a nuclear reactor, the surrounding <ref item="anvilcraftextrapower:uranium_rod"/> will produce a large area of radiation.
So when you want to dismantle a Nuclear Collector, please remove the <ref item="anvilcraftextrapower:uranium_rod"/> first.</warning>
