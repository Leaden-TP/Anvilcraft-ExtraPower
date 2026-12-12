---
navigation:
  title: "§3应力发电机"
  icon: "anvilcraftextrapower:stress_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:stress_generator
---

# 应力发电机

<item id="anvilcraftextrapower:stress_generator"/>

- 与**机械动力（Create）**联动的装置——将机械动力的 **应力（SU）** 与铁砧工艺的 **电力（kW）** 相互转换

# 合成

<recipe id="anvilcraftextrapower:stress_generator"/>

# 机制

- 初始为发电机，将应力转换为电力
- 被铁砧砸击后变为电动机，将电力转换为应力

## 发电机模式

- 对方块**右键长按**打开机械动力的滑条（也可以直接滚动滚轮），在 **1 ~ 256** 之间调整**力电系数**
- 消耗的应力与**力电系数、转速**成正比
- 每 64 SU 应力转换为 1kW 电力

## 电动机模式

- 对方块**右键长按**打开机械动力的滑条（也可以直接滚动滚轮），在 **1 ~ 256** 之间调整**力电系数**
- 消耗的电力和**力电系数**成正比
- 每 1kW 电力转换为 64 SU 应力
- 输出**转速**固定为**32 RPM**

