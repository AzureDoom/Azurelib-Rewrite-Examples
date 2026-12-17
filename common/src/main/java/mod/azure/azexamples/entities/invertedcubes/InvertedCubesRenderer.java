package mod.azure.azexamples.entities.invertedcubes;

import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

import mod.azure.azexamples.CommonMod;

public class InvertedCubesRenderer extends AzEntityRenderer<InvertedCubesEntity> {

    private static final ResourceLocation MODEL = CommonMod.modResource(
        "geo/entity/inverted_cubes.geo.json"
    );

    private static final ResourceLocation TEXTURE = CommonMod.modResource(
        "textures/entity/inverted_cubes.png"
    );

    public InvertedCubesRenderer(
        EntityRendererProvider.Context context
    ) {
        super(
            AzEntityRendererConfig.<InvertedCubesEntity>builder(MODEL, TEXTURE)
                .setRenderType(entity -> RenderType.entityCutout(TEXTURE))
                .setShadowRadius(0.5F)
                .build(),
            context
        );
    }
}
