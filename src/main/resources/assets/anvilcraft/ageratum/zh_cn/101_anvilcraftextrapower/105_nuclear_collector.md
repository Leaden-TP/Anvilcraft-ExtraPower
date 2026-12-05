---
navigation:
  title: "§6核电系统"
items:
  - anvilcraftextrapower:nuclear_collector
  - anvilcraftextrapower:uranium_rod
  - anvilcraftextrapower:frost_controller
---

# <ref item="anvilcraftextrapower:uranium_rod"/>

<item id="anvilcraftextrapower:uranium_rod"/>

- 核反应堆的重要部件
- 中间的一格是核心

# <ref item="anvilcraftextrapower:frost_controller"/>

<item id="anvilcraftextrapower:frost_controller"/>

- 类似于控制棒，主要用于控制和削弱<ref item="anvilcraftextrapower:uranium_rod"/>
- 可以使 7x5x7 范围内的水结冰，但当周围有<ref item="anvilcraftextrapower:uranium_rod"/>时会禁用该功能
- 在接入红石信号时会停用

# <ref item="anvilcraftextrapower:nuclear_collector"/>

<recipe id="anvilcraftextrapower:nuclear_collector"/>

- <ref item="anvilcraftextrapower:nuclear_collector"/>把核反应堆产生的能量转化为电能，但处理不慎会带来巨大的危险
- 两台<ref item="anvilcraftextrapower:nuclear_collector"/>的工作范围不能重合

# 核反应堆

## 启动

<row halign="center">
<item id="anvilcraftextrapower:nuclear_collector"/>
<item id="anvilcraftextrapower:uranium_rod"/>
<item id="anvilcraftextrapower:nuclear_bomb"/>
<item id="anvilcraft:plutonium_block"/>
</row>

- <ref item="anvilcraftextrapower:nuclear_collector"/>会将完全处于自身**5x3x5**范围内的<ref item="anvilcraftextrapower:uranium_rod"/>启动，吸收其核心产生的废热和能量
- <ref item="anvilcraftextrapower:nuclear_collector"/>也可以吸收自身**5x3x5**范围内的<ref item="anvilcraft:plutonium_block"/>和<ref item="anvilcraftextrapower:nuclear_bomb"/>产生的废热和能量

<info>

### 强加载

工作过程中，<ref item="anvilcraftextrapower:nuclear_collector"/>会强加载周围 **2 个区块**

</info>

## 热堆积

- 每个<ref item="anvilcraftextrapower:uranium_rod"/>、<ref item="anvilcraft:plutonium_block"/>和<ref item="anvilcraftextrapower:nuclear_bomb"/>都会使<ref item="anvilcraftextrapower:nuclear_collector"/>累积 5 点废热
- 周围的<ref item="anvilcraftextrapower:frost_controller"/>可以减少甚至消除<ref item="anvilcraftextrapower:uranium_rod"/>废热的产生
- 过高的废热会直接导致**核灾难**，因此必须及时冷却

## 降温冷却

<row halign="center">
<item id="minecraft:water_bucket"/>
<item id="minecraft:ice"/>
<item id="minecraft:packed_ice"/>
<item id="minecraft:blue_ice"/>
</row>

### 水库降温

- 所有与<ref item="anvilcraftextrapower:nuclear_collector"/>相连的水源和冰可以组成*水库*，高度不限，但水平方向不能超出 10 格，否则水库失效
- 计算水库大小时，每块冰等价于 2 格水
- 废热产生时会被水库**均摊**，水库每有 20 格水，就能减少一部分废热在<ref item="anvilcraftextrapower:nuclear_collector"/>中堆积

### 消耗方块降温

- <ref item="anvilcraftextrapower:nuclear_collector"/>会蒸发水库中的水，以降低自身废热
- 每蒸发一格水降低 5 点废热，冰则为 10 点

## 过热与爆炸

<item id="anvilcraftextrapower:mushroom_cloud"/>

- 当累积的废热 ≥ **682**（上限的 2/3）时，<ref item="anvilcraftextrapower:nuclear_collector"/>会进入**过热**状态，并对外输出红石信号 15
- 破坏**过热**的<ref item="anvilcraftextrapower:nuclear_collector"/>，或使累积的废热 ≥ **1024**，都会产生**核爆**！！！
- 核爆后，已启动但失去控制的<ref item="anvilcraftextrapower:uranium_rod"/>会持续释放大范围辐射
- 核爆后，留下来的<ref item="anvilcraftextrapower:frost_controller"/>会接管<ref item="anvilcraftextrapower:uranium_rod"/>并消除其辐射

## 发电

- 每个<ref item="anvilcraftextrapower:uranium_rod"/>、<ref item="anvilcraft:plutonium_block"/>和<ref item="anvilcraftextrapower:nuclear_bomb"/>都会使<ref item="anvilcraftextrapower:nuclear_collector"/>提供 1500kW 电力
- 在没有水库且安装了<ref item="anvilcraftextrapower:frost_controller"/>时，发电量会降低 **2/3**
