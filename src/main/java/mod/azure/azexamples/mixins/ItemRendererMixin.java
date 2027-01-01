package mod.azure.azexamples.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mod.azure.azexamples.items.gunwitharm.GunWithArmItem;

/**
 * Stops the "re-equip" dip of the held gun whenever its NBT changes (AzureLib's item IDs and animation commands touch
 * the stack).
 */
@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {

    @Inject(method = "updateEquippedItem", at = @At("TAIL"))
    private void azexamples$cancelAnimation(CallbackInfo ci) {
        EntityPlayer player = Minecraft.getMinecraft().thePlayer;

        if (player == null) {
            return;
        }

        ItemRendererAccessor accessor = (ItemRendererAccessor) this;
        ItemStack held = player.inventory.getCurrentItem();
        ItemStack rendered = accessor.azexamples$getItemToRender();

        if (
            held != null && rendered != null && held.getItem() instanceof GunWithArmItem
                && held.getItem() == rendered.getItem()
        ) {
            accessor.azexamples$setEquippedProgress(1.0F);
            accessor.azexamples$setPrevEquippedProgress(1.0F);
            accessor.azexamples$setItemToRender(held);
        }
    }
}
