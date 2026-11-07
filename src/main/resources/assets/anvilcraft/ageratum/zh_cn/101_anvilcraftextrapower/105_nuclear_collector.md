---
navigation:
    title: "§6集核器"
    icon: "anvilcraftextrapower:nuclear_collector"
    parent: anvilcraft_guideme:nuclear_theme.md
items:
  - anvilcraftextrapower:nuclear_collector
---


# 集核器

<item id="anvilcraftextrapower:nuclear_collector"/>

- 集核器是核反应堆的核心部件，它负责将核反应堆产生的能量转化为电能。
- 它拥有复杂的机制和较为繁多的信息显示，处理不慎会带来巨大的危险。

# 合成

<recipe id="anvilcraftextrapower:nuclear_collector"/>

# 机制

## 核反应堆

- 在它 5x5x3 的范围内，若有合法的<ref item="anvilcraftextrapower:uranium_rod"/>（即<ref item="anvilcraftextrapower:uranium_rod"/>的中部在该范围内），就会激活<ref item="anvilcraftextrapower:uranium_rod"/>构成核反应堆，并开始产生能量。

## 热与降温

- 在运行时，它会不断产生热量，在经过一段时间后会以自身为起点向上检查水体，并以正上方的最高水面为基准，消耗水方块（或冰）来降低热量。
- 当它过热时，它会加快消耗水方块的速度，以更快降温。

## 降温水库

- 在你放置集核器时，它会自动检查周围的水体，逐层检查水体是否合法。
- 当你佩戴<ref item="anvilcraft:anvil_hammer"/>时，它的电网会提示你最大平面水体范围。
- 不超出该范围的相连水体（以集核器的正上方为基准）都会被视为合法水体（仅水平方向受限，垂直方向可任意超出）。
- 如果你的水体不合法，集核器的降温系统会自动停止运行。
- 当成功构建水库时，会给予部分产热减免，并延长耗水的时间间隔。
- 如果水库为 0，那么发电量将被削减至三分之一。

## 发电、产热与降温规则

| 项目        | 规则                                                   |
|-----------|------------------------------------------------------|
| 有效铀棒发热值   | 默认为5                                                 |
| <ref item="anvilcraftextrapower:nuclear_bomb"/>发热值 | 5                                                    |
| 总发电量      | 取决于你放了几根铀棒，默认一根 1500kW                               |
| 核弹与钚块     | 也可以发电（与铀棒相同，但可以密堆），但发热量不能被减免（固定为 5），~~我觉得你把握不住（不是）~~ |
| 单次产热      | 一次检查中铀棒的产热之和                                         |
| 水源降温值     | 1                                                    |
| 任意冰块降温值   | 2                                                    |
| 单次降温      | 所有降温值之和乘以 5                                          |

## 异常情况以及处理方法

| 提示                  | 含义与处理方法 |
|---------------------|---------|
| **这个位置离另一个集核器太近了**   | 检查该集核器周围是否有其他集核器，如果有，请移动它们 |
| **过热！需要冷却！**         | 此时集核器过热，破坏或热量集满都会导致爆炸。请立即启用<ref item="anvilcraftextrapower:frost_controller"/>削弱或停用<ref item="anvilcraftextrapower:uranium_rod"/>，或者移除<ref item="anvilcraftextrapower:uranium_rod"/>，并确保降温系统正常，静待降温 |
| **无效水范围（它太大了！）**     | 你的水体不合法，集核器的降温系统会自动停止运行。请确保水库的每一层都不超出集核器提示的最大平面范围 |
| **没有铀棒在附近！**         | 请放置<ref item="anvilcraftextrapower:uranium_rod"/>在集核器的 5x5x3 范围内，使之构成核反应堆 |

<warning>
当你挖掉已经构成核反应堆的集核器时，周边的<ref item="anvilcraftextrapower:uranium_rod"/>会产生大范围辐射。
所以当你想要拆除集核器时，请先拆除<ref item="anvilcraftextrapower:uranium_rod"/>。</warning>

