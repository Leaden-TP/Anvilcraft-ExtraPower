---
navigation:
  title: "§3水力发电机"
  icon: "anvilcraftextrapower:hydroelectric_generator"
  parent: anvilcraft_guideme:anvilcraftextrapower.md
items:
  - anvilcraftextrapower:hydroelectric_generator
---

# 水力发电机

<item id="anvilcraftextrapower:hydroelectric_generator"/>

- 水力发电机是一种依靠水流液面高度变化来产生电能的装置，适合建造在水流落差明显的环境中。

# 合成

<recipe id="anvilcraftextrapower:hydroelectric_generator"/>

# 机制

## 工作原理

水力发电机每 tick 会采样其自身周围**水平 3x3 环形范围内的 8 个方块**的液面高度与流体状态，并与上一 tick 进行比较。

- 每 **40 tick（2 秒）** 为一个发电周期，周期结束时结算一次发电量。
- 只有当周围存在**流动的流体**（非水源方块）且方向判定有效时，才会产生电能。
- 液面高度变化越大、流动面越多，则发电量越高。

## 发电量计算

单个周期的发电量由以下部分组成：

- **流动面数**：3x3 环形被划分为**四个面**（北、东、南、西），每个面包含 3 个采样格。若某面内存在流动的流体，则该面计为 1 个有效流动面。
- **液面变化量**：所有采样格在本周期内液面高度变化绝对值之和。
- 基础公式为：`发电量 = 流动面数 × 每流动面发电系数 + 液面变化量 × 高度变化系数`
- 以上系数均可在配置文件中调整。

## 潮涌核心强化

当水力发电机在激活的潮涌核心的范围内时，其发电量会获得倍数加成。加成倍率取决于潮涌核心的框架数量。

- 具体倍率数值均可在配置文件中调整。


## 注意事项

- 水力发电机需要**流动的水**（或对应流体）才能工作，静水无法产生持续变化的液面高度。
- 若水流方向混乱（例如存在对冲水流），发电机的方向判定会失效，从而停止发电。
