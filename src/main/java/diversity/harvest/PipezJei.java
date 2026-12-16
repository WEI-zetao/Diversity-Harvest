package diversity.harvest;

import de.maxhenkel.pipez.gui.FilterScreen;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGhostIngredientHandler;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public final class PipezJei implements IModPlugin, IGhostIngredientHandler<FilterScreen> {
    @Override
    public Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath("diversity_harvest", "pipez_filter");
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGhostIngredientHandler(FilterScreen.class, this);
    }

    @Override
    public <I> List<Target<I>> getTargetsTyped(FilterScreen screen, ITypedIngredient<I> ingredient, boolean start) {
        if (!(ingredient.getIngredient() instanceof ItemStack)) return List.of();
        return List.of(new Target<I>() {
            public Rect2i getArea() {
                return new Rect2i(screen.getLeftPos() + 8, screen.getTopPos() + 17, 161, 18);
            }
            public void accept(I value) {
                if (value instanceof ItemStack stack) screen.onInsertStack(stack.copyWithCount(1));
            }
        });
    }

    @Override
    public void onComplete() {}
}
