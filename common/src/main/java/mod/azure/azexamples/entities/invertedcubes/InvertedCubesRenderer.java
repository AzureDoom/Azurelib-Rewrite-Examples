package mod.azure.azexamples.entities.invertedcubes;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

import mod.azure.azexamples.CommonMod;

public class InvertedCubesRenderer extends AzEntityRenderer<InvertedCubesEntity> {

    private static final Identifier MODEL = CommonMod.modResource(
        "geo/entity/inverted_cubes.geo.json"
    );

    private static final Identifier TEXTURE = CommonMod.modResource(
        "textures/entity/inverted_cubes.png"
    );

    public InvertedCubesRenderer(
        EntityRendererProvider.Context context
    ) {
        super(
            AzEntityRendererConfig.<InvertedCubesEntity>builder(MODEL, TEXTURE)
                .setRenderType(entity -> RenderTypes.entityCutoutCull(TEXTURE))
                .setShadowRadius(0.5F)
                .build(),
            context
        );
    }
}
