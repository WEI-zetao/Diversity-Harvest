# Diversity-Harvest

这是 O5 alpha.80 繁育种子客户端修复后的模组源码，包含 JEI 和 Pipez 兼容、高级种植盆、无线合成终端、种子和充能配方。

## 构建

使用 JDK 25。将下列 JAR 从 O5 开发环境或对应版本的整合包复制到 libs/，然后运行 Windows 下的 .\gradlew.bat build 或 Linux 下的 ./gradlew build。生成物位于 build/libs/。

ae2lt-2.1.4-beta4+26.3.ow5.2.jar
ae2wtlib-26.3.2-beta.jar
agritechevolved-4.0.0.3+neoforge-mc26.3.jar
appliedenergistics2-26.3.2-alpha.jar
de.mari_023.ae2wtlib_api-26.3.2-beta.jar
jei-26.3-neoforge-31.23.0.131.jar
Mekanism-26.3-10.8.0.ow5-txfix-all.jar
pipez-neoforge-1.2.33+26.3-ow5.1.jar
Powah-9.0.0-alpha.jar

src/ 包含模组源码和资源。loot/ 是单独部署的过载水晶簇掉落数据包源码，打包时将其内容置于 ZIP 根目录。common.conf 是单独部署的 Energized Power 配置。probe/ 和 verification.gradle 用于隔离服测试。第三方模组 JAR 需自备。
