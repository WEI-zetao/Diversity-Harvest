<div align="center">

# 🌾 Diversity-Harvest

**把生物掉落物制成繁育种子**

![Minecraft 26.3](https://img.shields.io/badge/Minecraft-26.3-509E45?style=for-the-badge)
![NeoForge 26.3.0.115](https://img.shields.io/badge/NeoForge-26.3.0.115-E48538?style=for-the-badge)
![JDK 25](https://img.shields.io/badge/JDK-25-5177BE?style=for-the-badge)

[模组特色](#-模组特色) · [源码构建](#-源码构建) · [仓库导览](#-仓库导览)

</div>

---

## ✦ 模组特色

- **22 种繁育种子** · 在工作台用小麦种子、末影珍珠和对应材料合成，包括骨头、烈焰棒和潜影壳等。
- **种植与收获** · 将种子放进 AgriTech Evolved 的种植盆，收获对应材料。运行时需要安装 AgriTech Evolved。
- **查找种子** · 种子集中在创造模式的「原材料」栏。装有 JEI 时也可以搜索种子并查看其合成配方。

## ⚙ 源码构建

安装 **JDK 25**，然后在仓库根目录运行 Gradle Wrapper。

**Windows**

```powershell
.\gradlew.bat build
```

**Linux**

```bash
./gradlew build
```

构建产物位于 `build/libs/`。

## ◈ 仓库导览

| 路径 | 内容 |
| --- | --- |
| [`src/`](src/) | 模组源码、物品资源、语言文件与配方。 |

> [!IMPORTANT]
> 当前模组 ID 为 `diversity_harvest`。使用旧版 `o5_harvest` 的存档需要迁移注册表 ID 后再升级。
