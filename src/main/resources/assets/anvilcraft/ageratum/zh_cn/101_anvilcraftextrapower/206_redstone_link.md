---
navigation:
  title: "§c红石收发器"
  icon: "anvilcraftextrapower:redstone_link"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:redstone_link
---

# 红石收发器

<item id="anvilcraftextrapower:redstone_link"/>

- 红石收发器是一种无线红石信号传输装置，支持跨维度、定点或有限范围的信号中继

> 享受无线的轻盈

# 合成

<recipe id="anvilcraftextrapower:redstone_link"/>

# 两种工作模式

<ref item="anvilcraftextrapower:redstone_link"/>具有**发送模式**和**接收模式**，可通过**潜行 + 空手 + 右键**切换。

发送模式下，它会读取周围六个相邻方块发出的红石信号，并发送给匹配的接收器。

## 信号标记

- **手持任意其他物品**对红石收发器**右键**，将该物品作为“信号标记”。
- 只有**标记相同**的发送端与接收端才能通信（不识别 NBT）。
- **空手右键**清除当前标记。

# 三种颜色模式

通过**潜行 + 空手 + 滚轮**切换颜色。**默认颜色是黄色**。

| 颜色     | 传输范围                | 说明                 |
|--------|---------------------|--------------------|
| 红色（全局） | **跨维度、无距离限制**       | 任意维度的红色接收端都能收到     |
| 黄色（范围） | 同一维度内距离 **≤ 128 格** | **默认颜色**，超出距离就会断开   |
| 蓝色（绑定） | 无视颜色、距离和维度          | **特殊锁定模式，无法用滚轮切换** |

- 滚轮只在 **红 ↔ 黄** 之间切换，蓝色只能通过放置已绑定接收器的红石收发器获得

## 超距绑定（蓝色模式）

- 手持<ref item="anvilcraftextrapower:redstone_link"/>物品，对**处于接收模式**的<ref item="anvilcraftextrapower:redstone_link"/>**右键**，即可将该接收器绑定到物品上。
- 之后**携带该物品放置**的红石收发器只会向绑定的接收器发送信号。
