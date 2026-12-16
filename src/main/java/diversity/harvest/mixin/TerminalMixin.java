package diversity.harvest.mixin;

import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import de.mari_023.ae2wtlib.wct.ItemWCT;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WirelessTerminalItem.class)
abstract class TerminalMixin {
    @Inject(method = "openFromInventory(Lnet/minecraft/world/entity/player/Player;Lappeng/menu/locator/ItemMenuHostLocator;Z)Z",
        at = @At("HEAD"), cancellable = true)
    private void o5$craftingMenu(Player player, ItemMenuHostLocator locator, boolean returning,
                                 CallbackInfoReturnable<Boolean> result) {
        if (!player.level().isClientSide() && locator.locateItem(player).getItem() instanceof ItemWCT terminal) {
            result.setReturnValue(terminal.tryOpen(player, locator, returning));
        }
    }
}
