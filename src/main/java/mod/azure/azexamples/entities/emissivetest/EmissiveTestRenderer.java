package mod.azure.azexamples.entities.emissivetest;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.render.layer.AzEmissiveMapLayer;
import mod.azure.azurelib.render.vertex.RenderType;

import mod.azure.azexamples.CommonMod;

/** Both variants use the same geometry; only the texture and its metadata differ. */
public class EmissiveTestRenderer extends AzEntityRenderer<EmissiveTestEntity> {

    private static final ResourceLocation MODEL = CommonMod.modResource("geo/entity/emissive_test.geo.json");

    private static final ResourceLocation STATIC = CommonMod.modResource("textures/entity/emissive_test.png");

    private static final ResourceLocation ANIMATED = CommonMod.modResource(
        "textures/entity/emissive_test_animated.png"
    );

    public EmissiveTestRenderer(RenderManager renderManager) {
        super(
            AzEntityRendererConfig.<EmissiveTestEntity>builder(entity -> MODEL, EmissiveTestRenderer::texture)
                .setRenderType(entity -> RenderType.entityCutoutNoCull(texture(entity)))
                .addRenderLayer(new AzEmissiveMapLayer<>())
                .setShadowRadius(0.4F)
                .build(),
            renderManager
        );
    }

    private static ResourceLocation texture(EmissiveTestEntity entity) {
        return entity instanceof EmissiveTestEntity.Animated ? ANIMATED : STATIC;
    }
}
