package mod.azure.azexamples.mixins;

import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemRenderer.class)
public interface ItemRendererAccessor {

    @Accessor("itemToRender")
    ItemStack azexamples$getItemToRender();

    @Accessor("itemToRender")
    void azexamples$setItemToRender(ItemStack stack);

    @Accessor("equippedProgress")
    void azexamples$setEquippedProgress(float progress);

    @Accessor("prevEquippedProgress")
    void azexamples$setPrevEquippedProgress(float progress);
}
