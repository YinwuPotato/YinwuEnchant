# YinwuEnchant · 自定义附魔

**v1.2.6** · [下载 YinwuEnchant-1.2.6.jar](https://github.com/YinwuPotato/YinwuEnchant/releases/download/v1.2.6/YinwuEnchant-1.2.6.jar) · [最新发布](https://github.com/YinwuPotato/YinwuEnchant/releases/latest) · Java 21 · Paper / Folia 1.21.8 · [LGPL-3.0](LICENSE)

为装备和工具提供 34 个自定义附魔。附魔数据和开关状态随物品保存在 PersistentDataContainer（PDC）中，不写入原版附魔注册表。

## v1.2.6 更新 · 灵魂绑定与附魔重载

- 灵魂绑定通过 Paper 的死亡事件保留装备，同时从掉落列表移除对应物品。死亡已取消或已开启保留背包时跳过处理。
- 重载或停用猫爪、狗头、幻影和失眠时取消旧的扫描任务，防止反复重载后效果叠加。怪物与玩家分属不同世界时跳过距离计算。
- 实体攻击统一从伤害事件入口分发，避免同一次攻击重复处理。移除按攻击者和目标长期保存的去重记录。

升级前请先让死亡画面中的玩家重生，确保旧版暂存在内存里的物品已归还。若同时安装死亡掉落或墓碑插件，建议在测试服检查交互。

## 安装与使用

将 `YinwuEnchant-1.2.6.jar` 放入服务器的 `plugins/` 目录，然后重启服务器。发布包内含 [YinwuPluginLib 1.0.4](https://github.com/YinwuPotato/YinwuPluginLib)，无需单独安装共享库。

执行 `/ye gui` 浏览附魔，或执行 `/ye toggle` 打开开关界面。[默认配置](src/main/resources/config.yml) 中可调整获取概率和各附魔参数。

## 命令

主命令名是 `/yinwuenchant`，别名 `/ye`（下表用别名简写）。

| 命令 | 说明 | 权限 |
|------|------|------|
| `/yinwuenchant` | 不带子命令 = 输出帮助 | `yinwu.enchant.use` |
| `/ye gui` | 打开附魔目录 GUI | `yinwu.enchant.use` |
| `/ye toggle` | 打开单物品附魔开关界面 | `yinwu.enchant.use` |
| `/ye give <玩家> <附魔> [等级]` | 为目标玩家的主手物品附魔 | `yinwu.enchant.admin` |
| `/ye givebook <玩家> <附魔> [等级]` | 给予附魔书 | `yinwu.enchant.admin` |
| `/ye reload` | 重载配置 | `yinwu.enchant.admin` |

## 附魔列表

| 附魔 | 效果 | 适用 | 来源 |
|------|------|------|------|
| 明目 | 无视黑暗效果 | 头盔 | 幽匿维度 |
| 黑暗行者 | 黑暗区域加速（3级） | 靴子 | 幽匿维度 |
| 外骨骼 | 减免摔落伤害（3级） | 护腿 | 幽匿维度 |
| 音波爆裂 | 蹲下蓄力发射音波 | 胸甲 | 幽匿维度 |
| 深层矿工 | 地下挖掘加速（5级） | 工具 | 幽匿维度 |
| 共振 | 盾牌反弹伤害 | 盾牌 | 幽匿维度 |
| 幽匿探测 | 望远镜高亮监守者 | 望远镜 | 幽匿维度 |
| 猫爪 | 恐吓苦力怕 | 靴子 | 击杀猪灵 |
| 狗头 | 恐吓骷髅 | 头盔 | 击杀潜影贝 |
| 幻影 | 驱离幻翼 | 胸甲 | 击杀幻翼 |
| 切肉大师 | 额外肉类掉落（3级），联动抢夺+火焰附加→熟肉 | 剑 | 击杀掠夺者 |
| 丰收 | 右键收获作物+自动补种 | 锄头 | 钓鱼 |
| 熔化 | 自动熔炼方块（100+配方） | 工具 | 击杀岩浆怪(10%) |
| 拾翠 | 草丛掉落绿宝石 | 锄头 | 击杀流浪商人(10%) |
| 灵魂绑定 | 死亡保留物品 | 全装备 | 击杀幻术师(2%) |
| 熔岩行者 | 熔岩行走，离开后还原 | 靴子 | 击杀炽足兽(5%) |
| 马蹄 | 提高步高（2级） | 靴子 | 附魔台/铁砧 |
| 气囊 | 减少鞘翅撞墙伤害（3级） | 鞘翅 | 击杀蝙蝠(5%) |
| 护佑 | 不死图腾→传送重生点 | 胸甲 | 击杀监守者(10%) |
| 吸血鬼诅咒 | [负面] 白天燃烧，夜晚回复 | 头盔 | 诅咒 |
| 失眠 | [负面] 无法入睡，夜晚力量/夜视，唱片机可安抚 | 头盔 | 诅咒 |

### NeoEnchant 移植附魔（v1.2.5 新增 13 个）

| 附魔 | 效果 | 适用 | 来源 |
|------|------|------|------|
| 连锁挖矿 | 非潜行挖同矿脉，联动时运 | 镐 | 击杀铁傀儡 |
| 暴击 | 概率破甲 25% | 剑 | 击杀卫道士 |
| 生命汲取 | 攻击命中回复生命 | 剑 | 击杀女巫 |
| 狂怒 | 攻击 +5 / 护甲 -3 | 盔甲 | 击杀猪灵蛮兵 |
| 毒素 | 攻击使目标中毒 | 剑 | 击杀洞穴蜘蛛 |
| 回声射击 | 箭命中音爆 AOE | 弓/弩 | 击杀监守者 |
| 风暴之箭 | 箭命中召唤闪电（视觉+AoE+冷却） | 弓/弩 | 击杀溺尸 |
| 爆炸之箭 | 箭命中产生爆炸（火焰+TNT 混合特效） | 弓/弩 | 击杀苦力怕 |
| 脆弱诅咒 | [负面] 耐久损耗加快 | 耐久类 | 击杀铁傀儡(30%) / 附魔台 |
| 附魔诅咒 | [负面] 无法再附魔/铁砧修改 | 耐久类 | 击杀唤魔者(30%) / 附魔台 |
| 笨拙诅咒 | [负面] 削弱武器伤害 | 剑 | 击杀僵尸(30%) / 附魔台 |
| 矮人化 | [负面] 体型缩小+攻击削弱 | 护腿 | 击杀史莱姆(30%) / 附魔台 |
| 巨人化 | [负面] 体型变大 | 护腿 | 击杀岩浆怪(30%) / 附魔台 |

> 5 个诅咒的怪物掉落概率均为 30%；附魔台路径由 `enchanting-table.include-curses: true` 控制。

## Deeper Dark 附魔拦截（v1.2.5 新增）

Deeper Dark 数据包产出的原版附魔书（`deeper_dark:*`，行为靠数据包函数）在 Folia 上**不生效**。YinwuEnchant 在铁砧/附魔台自动拦截，将 `deeper_dark:clearsight / darkspeed / resonate / safefall / shrieker_sense / sonic_boom / undermine` 转换成对应的 YinwuEnchant 附魔，使其真正生效。

## 附魔独立开关（v1.2.4 新增，v1.2.5 优化）

玩家可在游戏内对**单个物品上的每个自定义附魔**独立开启/关闭（27 格单格按钮布局）：

1. `/ye gui` 打开附魔目录 → 点**正中**的「附魔开关」（或直接 `/ye toggle`）
2. 把物品放入二级界面左侧格子（支持 shift 点击整组放入）
3. 右侧列出该物品的全部自定义附魔，点击按钮切换

**禁用效果：**
- 该附魔效果立即失效（如关闭切肉大师后击杀不再额外掉肉）
- 物品 Lore 对应行变为**删除线灰字 + 「(已禁用)」**
- 该物品全部自定义附魔禁用后不再发光
- 开关状态写入物品 PDC，取出界面后永久生效；不影响物品原生属性与其他附魔
- **诅咒类附魔（5 个）无法关闭**：显示锁定图标，点击无效（`setDisabled` 层也拒绝）

## 原版互斥

通过 `getExclusiveEnchantments()` 自定义互斥关系，在附魔台/铁砧应用时检查跳过：

- 熔化 / 丰收 ↔ **精准采集**（Silk Touch）
- 熔岩行者 ↔ **冰霜行者**（Frost Walker）

## 获取方式

- **怪物掉落** — 特定怪物按稀有度概率掉落对应附魔书（常见 0.10 / 稀有 0.05 / 极稀有 0.02 / 负面 0.30）
- **钓鱼** — 部分附魔可通过钓鱼获得
- **附魔台** — 附魔时按稀有度加权附加随机自定义附魔（可配概率/诅咒开关）
- **铁砧合并** — 两本同等级附魔书可合并升级
- **铁砧应用** — 附魔书应用到物品；v1.2.5 起**显示附魔花费**、支持 **shift+点击** 批量取走、满级重复合并不再显示冗余预览

## 架构

```
YinwuEnchant
├── YinwuEnchantments       # 主类（extends YinwuPlugin）
├── enchantments/           # 34 个附魔实现
├── gui/
│   ├── EnchantmentGUI           # /ye gui 附魔目录 GUI
│   └── EnchantmentToggleGUI     # 二级界面：单物品附魔独立开关
├── manager/
│   ├── EnchantmentManager            # 附魔管理器 + 事件订阅者模式
│   ├── EnchantmentAcquisitionManager # 获取系统（掉落/钓鱼/附魔台/铁砧）
│   ├── EnchantmentLore               # Lore 显示（含禁用态删除线）
│   ├── ConfigManager                 # 配置管理
│   └── CommandHandler                # /ye 命令
└── api/                    # EnchantAPIImpl（ServicesManager）
```

## 从源码构建

使用 JDK 21 和 Maven 3.9，按 Paper API 1.21.8 编译。仓库内的 [父 POM](parent/pom.xml) 管理编译和打包配置。

首次构建，请先将 [YinwuPluginLib 1.0.4](https://github.com/YinwuPotato/YinwuPluginLib) 和它的父 POM 安装到本地 Maven 仓库。已有对应版本时可直接执行第二组命令。

```bash
git clone --branch v1.0.4 --depth 1 https://github.com/YinwuPotato/YinwuPluginLib.git
cd YinwuPluginLib
mvn -N -f parent/pom.xml install
mvn clean install
cd ..

git clone --branch v1.2.6 --depth 1 https://github.com/YinwuPotato/YinwuEnchant.git
cd YinwuEnchant
mvn clean package
```

生成的文件为 `target/YinwuEnchant-1.2.6.jar`。请使用完整 JAR，`original-` 开头的文件不包含运行库。

## 相关链接

- 仓库：[github.com/YinwuPotato/YinwuEnchant](https://github.com/YinwuPotato/YinwuEnchant)
- 关联：[YinwuForge](https://github.com/YinwuPotato/YinwuForge) | [YinwuRaid](https://github.com/YinwuPotato/YinwuRaid)
- 作者：Qumingjam

## 许可证

本项目采用 [GNU LGPL v3](LICENSE)。配套的 GNU GPL v3 全文见 [COPYING](COPYING)。
