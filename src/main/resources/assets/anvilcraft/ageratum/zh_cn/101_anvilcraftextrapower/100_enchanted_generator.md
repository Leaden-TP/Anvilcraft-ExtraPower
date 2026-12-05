---
navigation:
  title: "§3附魔发电机"
  icon: "anvilcraftextrapower:enchanted_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:enchanted_generator
---

# 附魔发电机

- 附魔发电机是一种以附魔书为能源的发电机

> （收编自铁砧工艺：猪+）

<item id="anvilcraftextrapower:enchanted_generator"/>

# 合成

<recipe id="anvilcraftextrapower:enchanted_generator"/>

# 功能

## 常规工作模式

- 寻找以自身为中心 3x3x3 范围内<ref item="minecraft:chiseled_bookshelf"/>上的附魔书
- 每级附魔提供 2kW 能量
- 最大发电量：1024kW
- 不消耗附魔书

<structure id="../../structures/enchanted_generator.nbt"/>

## 超频工作模式

*常规工作模式*下，当附魔能提供的能量超过常规最大发电量 100kW（即达到 1124kW）时，进入*超频工作模式*

- 每级附魔提供 16kW 能量（8 倍于常规工作模式）
- 最大发电量：32768kW
- 吞噬附魔书，吞噬间隔与发电量成反比，发电量达到上限时为 10s
