
package mod.azure.azexamples.mixins;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import mod.azure.azexamples.items.gunwitharm.GunWithArmItem;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Inject(
        method = "sendClickBlockToController",
        at = @At("HEAD"),
        cancellable = true
    )
    private void azexamples$handleBlockBreaking(
        int button,
        boolean leftClick,
        CallbackInfo ci
    ) {
        if (button == 0 && GunWithArmItem.isUsingGun(Minecraft.getMinecraft().thePlayer)) {
            ci.cancel();
        }
    }

    @Inject(
        method = "clickMouse",
        at = @At("HEAD"),
        cancellable = true
    )
    private void azexamples$onClickMouse(int button, CallbackInfo ci) {
        Minecraft mc = Minecraft.getMinecraft();

        if (
            button == 0 && mc.thePlayer != null &&
                mc.thePlayer.getCurrentEquippedItem() != null &&
                mc.thePlayer.getCurrentEquippedItem().getItem() instanceof GunWithArmItem
        ) {
            ci.cancel();
        }
    }
}
