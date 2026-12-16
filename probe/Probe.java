package o5.probe;

import com.misterd.agritechevolved.blockentity.custom.AdvancedPlanterBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.transfer.item.ItemResource;

@Mod("o5_probe")
public class Probe {
    public Probe() {
        NeoForge.EVENT_BUS.addListener(Probe::check);
    }

    static void check(ServerStartedEvent event) {
        if (!Boolean.getBoolean("o5.isolated")) return;
        var level = event.getServer().overworld();
        var pos = new BlockPos(0, 220, 0);
        var cluster = BuiltInRegistries.BLOCK.getValue(Identifier.parse("ae2lt:overload_crystal_cluster"));
        var actor = new net.minecraft.world.entity.item.ItemEntity(level, 0, 220, 0, new ItemStack(Items.STONE));
        var enchantments = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        for (int mode = 0; mode < 3; mode++) {
            var tool = new ItemStack(Items.DIAMOND_PICKAXE);
            if (mode == 1) tool.enchant(enchantments.getOrThrow(Enchantments.SILK_TOUCH), 1);
            if (mode == 2) tool.enchant(enchantments.getOrThrow(Enchantments.FORTUNE), 3);
            int max = 0;
            for (int i = 0; i < 32; i++) {
                var drops = Block.getDrops(cluster.defaultBlockState(), level, pos, null, actor, tool);
                String id = mode == 1 ? "ae2lt:overload_crystal_cluster" : "ae2lt:overload_crystal";
                if (drops.size() != 1 || !drops.getFirst().is(BuiltInRegistries.ITEM.getValue(Identifier.parse(id))))
                    throw new IllegalStateException("Unexpected loot " + drops);
                max = Math.max(max, drops.getFirst().getCount());
            }
            System.out.println("O5CHECK loot mode=" + mode + " max=" + max);
            if (mode == 0 && max != 4 || mode == 1 && max != 1 || mode == 2 && max <= 4)
                throw new IllegalStateException("Incorrect harvest");
        }
        var block = BuiltInRegistries.BLOCK.getValue(Identifier.parse("agritechevolved:advanced_planter"));
        for (int mode = 0; mode < 3; mode++) {
            level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            level.setBlockAndUpdate(pos, block.defaultBlockState());
            var planter = (AdvancedPlanterBlockEntity) level.getBlockEntity(pos);
            var seed = BuiltInRegistries.ITEM.getValue(Identifier.parse("diversity_harvest:bone_seed"));
            planter.inventory.set(0, ItemResource.of(seed), 1);
            planter.inventory.set(1, ItemResource.of(Blocks.FARMLAND.asItem()), 1);
            boolean found = false;
            for (int tick = 1; tick <= 2400 && !found; tick++) {
                if (mode == 1 || mode == 2 && tick % 2 == 0) planter.receiveEnergy(128, false);
                AdvancedPlanterBlockEntity.tick(level, pos, level.getBlockState(pos), planter);
                for (int i = 0; i < planter.inventory.size(); i++) {
                    if (planter.getStack(i).is(Items.BONE)) {
                        System.out.println("O5CHECK planter mode=" + mode + " ticks=" + tick);
                        found = true;
                        break;
                    }
                }
            }
            if (!found) throw new IllegalStateException("Planter stalled mode=" + mode);
        }
        System.out.println("O5CHECK PASS");
    }
}
