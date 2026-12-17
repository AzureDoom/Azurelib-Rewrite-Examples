package mod.azure.azexamples;

import mod.azure.azexamples.entities.creeper.CreeperRenderer;
import mod.azure.azurelib.render.armor.AzArmorRendererRegistry;
import mod.azure.azurelib.render.entity.AzEntityRendererRegistry;
import mod.azure.azurelib.render.item.AzItemRendererRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Objects;

import mod.azure.azexamples.blocks.StargateBlockItemRenderer;
import mod.azure.azexamples.blocks.blockentity.StargateBlockRenderer;
import mod.azure.azexamples.blocks.jukebox.JukeboxResonatorRenderer;
import mod.azure.azexamples.entities.doomhunter.DoomHunterRenderer;
import mod.azure.azexamples.entities.gremlin.GremlinRenderer;
import mod.azure.azexamples.entities.invertedcubes.InvertedCubesRenderer;
import mod.azure.azexamples.entities.juravenator.JuravenatorRenderer;
import mod.azure.azexamples.entities.manul.ManulRenderer;
import mod.azure.azexamples.entities.marauder.MarauderRenderer;
import mod.azure.azexamples.entities.marine.MarineRenderer;
import mod.azure.azexamples.entities.meshtest.MeshTestRenderer;
import mod.azure.azexamples.entities.optimusprime.OptimusPrimeRenderer;
import mod.azure.azexamples.items.PistolRenderer;
import mod.azure.azexamples.items.armors.DoomicornArmorRenderer;
import mod.azure.azexamples.items.gunwitharm.GunWithArmRenderer;
import mod.azure.azexamples.items.netheritereplace.NetheriteSwordRenderer;
import mod.azure.azexamples.items.netheritereplace.armor.NetheriteArmorRenderer;
import mod.azure.azexamples.registry.BlockRegistry;
import mod.azure.azexamples.registry.EntityRegistry;
import mod.azure.azexamples.registry.ItemRegistry;

@EventBusSubscriber(modid = CommonStrings.MOD_ID, value = Dist.CLIENT)
public class NeoForgeClientMod {

    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            AzItemRendererRegistry.register(Items.NETHERITE_SWORD, NetheriteSwordRenderer::new);
            AzArmorRendererRegistry.register(
                NetheriteArmorRenderer::new,
                Items.NETHERITE_HELMET,
                Items.NETHERITE_CHESTPLATE,
                Items.NETHERITE_LEGGINGS,
                Items.NETHERITE_BOOTS
            );
            AzItemRendererRegistry.register(ItemRegistry.PISTOL.get(), PistolRenderer::new);
            AzItemRendererRegistry.register(ItemRegistry.PEACEMAKER.get(), GunWithArmRenderer::new);
            AzItemRendererRegistry.register(BlockRegistry.STARGATE_ITEM.get(), StargateBlockItemRenderer::new);
            AzArmorRendererRegistry.register(
                DoomicornArmorRenderer::new,
                ItemRegistry.DOOMICORN_HELMET.get(),
                ItemRegistry.DOOMICORN_CHESTPLATE.get(),
                ItemRegistry.DOOMICORN_LEGGINGS.get(),
                ItemRegistry.DOOMICORN_BOOTS.get()
            );

            AzEntityRendererRegistry.replace(EntityTypes.CREEPER, CreeperRenderer::new);
        });
    }

    @SubscribeEvent
    public static void registerRenderers(final RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) {
            registerEntityRenderer(EntityRegistry.DOOMHUNTER.get(), DoomHunterRenderer::new);
            registerEntityRenderer(EntityRegistry.MARAUDER.get(), MarauderRenderer::new);
            registerEntityRenderer(EntityRegistry.MANUL.get(), ManulRenderer::new);
            registerEntityRenderer(EntityRegistry.JURAVENATOR.get(), JuravenatorRenderer::new);
            registerEntityRenderer(EntityRegistry.MARINE.get(), MarineRenderer::new);
            registerEntityRenderer(EntityRegistry.GREMLIN.get(), GremlinRenderer::new);
            registerEntityRenderer(EntityRegistry.OPTIMUSPRIME.get(), OptimusPrimeRenderer::new);
            registerEntityRenderer(EntityRegistry.INVERTED_CUBES.get(), InvertedCubesRenderer::new);

            EntityRegistry.MESH_TESTS.forEach(
                type -> registerEntityRenderer(type.get(), MeshTestRenderer::new)
            );
        }

        if (event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) {
            registerBlockRenderer(
                EntityRegistry.STARGATE_BLOCK_ENTITY.get(),
                ctx -> new StargateBlockRenderer()
            );

            registerBlockRenderer(
                BlockEntityTypes.JUKEBOX,
                ctx -> new JukeboxResonatorRenderer()
            );
        }
    }

    private static <T extends Entity> void registerEntityRenderer(
        EntityType<? extends T> type,
        EntityRendererProvider<T> provider
    ) {
        Registry.register(
            BuiltInClientRegistries.ENTITY_RENDERER,
            Objects.requireNonNull(BuiltInRegistries.ENTITY_TYPE.getKey(type)),
            (EntityRendererProvider<T>) provider::create
        );
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockRenderer(
        BlockEntityType<? extends T> type,
        BlockEntityRendererProvider<T, S> provider
    ) {
        Registry.register(
            BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
            Objects.requireNonNull(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)),
            (BlockEntityRendererProvider<T, S>) provider::create
        );
    }
}
