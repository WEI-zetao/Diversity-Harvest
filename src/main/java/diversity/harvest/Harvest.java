package diversity.harvest;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("diversity_harvest")
public final class Harvest {
    public Harvest(IEventBus bus) {
        var items = DeferredRegister.createItems("diversity_harvest");
        items.registerSimpleItem("blaze_bundle");
        for (String drop : new String[] {
            "rotten_flesh",
            "bone",
            "string",
            "spider_eye",
            "gunpowder",
            "slime_ball",
            "ender_pearl",
            "blaze_rod",
            "ghast_tear",
            "magma_cream",
            "phantom_membrane",
            "leather",
            "feather",
            "ink_sac",
            "glow_ink_sac",
            "prismarine_shard",
            "prismarine_crystals",
            "breeze_rod",
            "rabbit_hide",
            "rabbit_foot",
            "honeycomb",
            "shulker_shell"
        }) {
            items.registerSimpleItem(drop + "_seed");
        }
        items.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
                items.getEntries().forEach(item -> event.accept(item.get()));
            }
        });
    }
}
