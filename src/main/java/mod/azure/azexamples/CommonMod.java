package mod.azure.azexamples;

import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.TickRegistry;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.Configuration;

import mod.azure.azurelib.animation.cache.AzIdentityRegistry;

import mod.azure.azexamples.entities.manul.ManulAnimationDispatcher;
import mod.azure.azexamples.events.DiamondArmorEvents;
import mod.azure.azexamples.registry.BlockRegistry;
import mod.azure.azexamples.registry.EntityRegistry;
import mod.azure.azexamples.registry.ItemRegistry;

public final class CommonMod {

    private CommonMod() {}

    public static ResourceLocation modResource(String name) {
        return new ResourceLocation(CommonStrings.MOD_ID, name);
    }

    /**
     * 1.6.4 has no registry events; blocks, items, tile entities and entities are registered during pre-init.
     */
    public static void preInit(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        config.load();
        BlockRegistry.register(config);
        ItemRegistry.register(config);
        config.save();
        EntityRegistry.register();
    }

    /**
     * Common setup. Item identities are registered on both sides so server-created stacks of animated items get an
     * AzureLib ID too.
     */
    public static void init() {
        ManulAnimationDispatcher.init();
        AzIdentityRegistry.register(
            ItemRegistry.PEACEMAKER,
            ItemRegistry.PISTOL,
            ItemRegistry.DOOMICORN_HELMET,
            ItemRegistry.DOOMICORN_CHESTPLATE,
            ItemRegistry.DOOMICORN_LEGGINGS,
            ItemRegistry.DOOMICORN_BOOTS,
            BlockRegistry.stargateItem(),
            Item.swordDiamond,
            Item.helmetDiamond,
            Item.plateDiamond,
            Item.legsDiamond,
            Item.bootsDiamond
        );
        TickRegistry.registerTickHandler(new DiamondArmorEvents(), Side.SERVER);
    }
}
