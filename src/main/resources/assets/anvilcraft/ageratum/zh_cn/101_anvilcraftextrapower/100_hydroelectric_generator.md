---
navigation:
  title: "§3水轮发电机"
  icon: "anvilcraftextrapower:hydroelectric_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:hydroelectric_generator
---

# 水轮发电机

<item id="anvilcraftextrapower:hydroelectric_generator"/>

- 水轮发电机依靠水流液面的高度变化产生电能，适合建造在水流落差明显的环境中

# 合成

<recipe id="anvilcraftextrapower:hydroelectric_generator"/>

# 发电方式

## 水流发电

- 非主要能量来源
- 检测紧贴机器的 4 个面
- 每个面的 3 格方块只要有 1 格**流动液体**，该面提供 4kW 能量

<info>
如果仅西南角有一格流动的流体，则西面和南面各提供 4kW 能量
</info>

<info>
水轮发电机惯性大，发电量每秒只会变化 1kW
</info>

<warning>
若四个面的水流方向**顺逆冲突**（同一周期内既有顺时针又有逆时针），则四个面都不提供能量
</warning>

<structure id="../../structures/hydroelectric_generator_1.nbt"/>

> 橙色玻璃下发电 4kW，黄色 8kW，绿色 12kW

## 液位差发电

- 主要能量来源
- 检测机器扇叶接触到的 8 个相邻格子
- 每个格子内，液体的高度（level）变化越大，发电量越多

<structure id="../../structures/hydroelectric_generator_2.nbt"/>

> 该结构使用活塞改变液位高度，使其不断在 0 和 7 之间变化

<info>
两种发电方式会一起结算，结算后的发电量默认不会超过 32kW
</info>

<info>
最大发电量受到液体密度影响，如果液体的密度是水的 2 倍，最大发电量也会提高到 2 倍——64kW
</info>

## 潮涌核心增幅

- 激活的<ref item="minecraft:conduit"/>能提升其影响范围内<ref item="anvilcraftextrapower:hydroelectric_generator"/>的发电效率
- 完全激活的<ref item="minecraft:conduit"/>可以使发电量提升 4 倍，最大发电量提升 2.5 倍
