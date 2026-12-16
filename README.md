<div align="center">

# 🌾 Diversity-Harvest

**为 Minecraft 自动化整合包打造的农业扩展与模组联动**

![Minecraft 26.3](https://img.shields.io/badge/Minecraft-26.3-509E45?style=for-the-badge)
![NeoForge 26.3.0.115](https://img.shields.io/badge/NeoForge-26.3.0.115-E48538?style=for-the-badge)
![JDK 25](https://img.shields.io/badge/JDK-25-5177BE?style=for-the-badge)

[模组特色](#-模组特色) · [源码构建](#-源码构建) · [仓库导览](#-仓库导览)

</div>

---

## ✦ 模组特色

Diversity-Harvest 起源于 O5 整合包。它将部分生物掉落物纳入种植产线，并为种植盆、物流过滤和无线合成补充联动。

| 模组联动 | 游戏内体验 |
| --- | --- |
| 🌱 **繁育种子** | 种植骨头、末影珍珠、烈焰棒等材料，并在 JEI 中搜索对应的繁育种子。 |
| ⚡ **AgriTech Evolved** | 高级种植盆在缺电时仍能按基础种植盆的速度积累进度，供电切换时继续处理当前作物。 |
| 🔎 **JEI × Pipez** | 把 JEI 中的物品直接拖进 Pipez 过滤界面，用于设置过滤条件。 |
| 📡 **Applied Energistics 2** | 为 AE2 Wireless Terminals 的无线合成终端接入对应的合成界面。 |
| 🔋 **充能配方** | 提供烈焰水晶块等材料的充能配方。 |

## ⚙ 源码构建

安装 **JDK 25**，并将下表中的依赖 JAR 从 O5 开发环境或对应版本的整合包复制到项目根目录的 `libs/`。Gradle 会从该目录读取本地编译依赖。

<details>
<summary><strong>展开查看依赖 JAR 清单</strong></summary>

| 组件 | 文件名 |
| --- | --- |
| AE2 LT | `ae2lt-2.1.4-beta4+26.3.ow5.2.jar` |
| AE2 Wireless Terminals | `ae2wtlib-26.3.2-beta.jar` |
| AE2 Wireless Terminals API | `de.mari_023.ae2wtlib_api-26.3.2-beta.jar` |
| AgriTech Evolved | `agritechevolved-4.0.0.3+neoforge-mc26.3.jar` |
| Applied Energistics 2 | `appliedenergistics2-26.3.2-alpha.jar` |
| JEI | `jei-26.3-neoforge-31.23.0.131.jar` |
| Mekanism | `Mekanism-26.3-10.8.0.ow5-txfix-all.jar` |
| Pipez | `pipez-neoforge-1.2.33+26.3-ow5.1.jar` |
| Powah | `Powah-9.0.0-alpha.jar` |

</details>

**Windows**

```powershell
.\gradlew.bat build
```

**Linux**

```bash
./gradlew build
```

构建产物位于 `build/libs/`。第三方模组 JAR 需自备。

## ◈ 仓库导览

| 路径 | 内容 |
| --- | --- |
| [`src/`](src/) | 模组源码、Mixin、物品资源、语言文件与配方。 |
| [`loot/`](loot/) | 独立部署的过载水晶簇掉落数据包。打包时将此目录的内容放在 ZIP 根目录。 |
| [`common.conf`](common.conf) | 独立部署的 Energized Power 配置。 |
| [`probe/`](probe/) · [`verification.gradle`](verification.gradle) | 隔离服务端验证所用的探针模组和 Gradle 脚本。 |

> [!IMPORTANT]
> 当前模组 ID 为 `diversity_harvest`。使用旧版 `o5_harvest` 的存档需要迁移注册表 ID 后再升级。
