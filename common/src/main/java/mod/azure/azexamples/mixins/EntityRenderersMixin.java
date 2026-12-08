package mod.azure.azexamples.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mod.azure.azexamples.entities.creeper.CreeperRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderers.class)
public class EntityRenderersMixin {

    @WrapOperation(
            method = "createEntityRenderers",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/EntityRendererProvider;create(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;)Lnet/minecraft/client/renderer/entity/EntityRenderer;"
            )
    )
    private static EntityRenderer<?, ?> azexamples$replaceCreeperRenderer(
            EntityRendererProvider<?> provider,
            EntityRendererProvider.Context context,
            Operation<EntityRenderer<?, ?>> original
    ) {
        var renderer = original.call(provider, context);

        if (renderer instanceof net.minecraft.client.renderer.entity.CreeperRenderer) {
            return new CreeperRenderer(context);
        }

        return renderer;
    }
}
