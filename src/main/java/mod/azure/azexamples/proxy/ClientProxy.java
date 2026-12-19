package mod.azure.azexamples.proxy;

import net.minecraft.block.BlockJukebox;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.init.Items;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

import mod.azure.azurelib.render.armor.AzArmorRendererRegistry;
import mod.azure.azurelib.render.item.AzItemRendererRegistry;

import mod.azure.azexamples.blocks.StargateBlockItemRenderer;
import mod.azure.azexamples.blocks.blockentity.StargateBlockEntity;
import mod.azure.azexamples.blocks.blockentity.StargateBlockRenderer;
import mod.azure.azexamples.blocks.jukebox.JukeboxResonatorRenderer;
import mod.azure.azexamples.entities.creeper.CreeperRenderer;
import mod.azure.azexamples.entities.doomhunter.DoomHunterEntity;
import mod.azure.azexamples.entities.doomhunter.DoomHunterRenderer;
import mod.azure.azexamples.entities.emissivetest.EmissiveTestEntity;
import mod.azure.azexamples.entities.emissivetest.EmissiveTestRenderer;
import mod.azure.azexamples.entities.gremlin.GremlinEntity;
import mod.azure.azexamples.entities.gremlin.GremlinRenderer;
import mod.azure.azexamples.entities.juravenator.JuravenatorEntity;
import mod.azure.azexamples.entities.juravenator.JuravenatorRenderer;
import mod.azure.azexamples.entities.manul.ManulEntity;
import mod.azure.azexamples.entities.manul.ManulRenderer;
import mod.azure.azexamples.entities.marauder.MarauderEntity;
import mod.azure.azexamples.entities.marauder.MarauderRenderer;
import mod.azure.azexamples.entities.marine.MarineEntity;
import mod.azure.azexamples.entities.marine.MarineRenderer;
import mod.azure.azexamples.entities.meshtest.MeshTestRenderer;
import mod.azure.azexamples.entities.meshtest.MeshTestVariant;
import mod.azure.azexamples.entities.optimusprime.OptimusPrimeEntity;
import mod.azure.azexamples.entities.optimusprime.OptimusPrimeRenderer;
import mod.azure.azexamples.items.PistolRenderer;
import mod.azure.azexamples.items.armors.DoomicornArmorRenderer;
import mod.azure.azexamples.items.diamondreplace.DiamondSwordRenderer;
import mod.azure.azexamples.items.diamondreplace.armor.DiamondArmorRenderer;
import mod.azure.azexamples.items.gunwitharm.GunWithArmRenderer;
import mod.azure.azexamples.profiler.AzProfilerCommand;
import mod.azure.azexamples.registry.BlockRegistry;
import mod.azure.azexamples.registry.EntityRegistry;
import mod.azure.azexamples.registry.ItemRegistry;

public class ClientProxy extends CommonProxy {

    @Override
    public void preInit() {
        RenderingRegistry.registerEntityRenderingHandler(DoomHunterEntity.class, DoomHunterRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(MarauderEntity.class, MarauderRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(ManulEntity.class, ManulRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(JuravenatorEntity.class, JuravenatorRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(MarineEntity.class, MarineRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(GremlinEntity.class, GremlinRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(OptimusPrimeEntity.class, OptimusPrimeRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCreeper.class, CreeperRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(EmissiveTestEntity.class, EmissiveTestRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(EmissiveTestEntity.Animated.class, EmissiveTestRenderer::new);
        for (MeshTestVariant variant : MeshTestVariant.values()) {
            RenderingRegistry.registerEntityRenderingHandler(
                EntityRegistry.meshTestClass(variant),
                MeshTestRenderer::new
            );
        }
    }

    @Override
    public void init() {
        ClientCommandHandler.instance.registerCommand(new AzProfilerCommand());

        ClientRegistry.bindTileEntitySpecialRenderer(StargateBlockEntity.class, new StargateBlockRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(
            BlockJukebox.TileEntityJukebox.class,
            new JukeboxResonatorRenderer()
        );

        AzItemRendererRegistry.register(Items.DIAMOND_SWORD, DiamondSwordRenderer::new);
        AzArmorRendererRegistry.register(
            DiamondArmorRenderer::new,
            Items.DIAMOND_HELMET,
            Items.DIAMOND_CHESTPLATE,
            Items.DIAMOND_LEGGINGS,
            Items.DIAMOND_BOOTS
        );
        AzItemRendererRegistry.register(ItemRegistry.PISTOL, PistolRenderer::new);
        AzItemRendererRegistry.register(ItemRegistry.PEACEMAKER, GunWithArmRenderer::new);
        AzItemRendererRegistry.register(BlockRegistry.STARGATE_ITEM, StargateBlockItemRenderer::new);
        AzArmorRendererRegistry.register(
            DoomicornArmorRenderer::new,
            ItemRegistry.DOOMICORN_HELMET,
            ItemRegistry.DOOMICORN_CHESTPLATE,
            ItemRegistry.DOOMICORN_LEGGINGS,
            ItemRegistry.DOOMICORN_BOOTS
        );
    }
}
