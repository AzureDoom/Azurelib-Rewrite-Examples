package mod.azure.azexamples.registry;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraftforge.common.Configuration;

import mod.azure.azexamples.CommonStrings;
import mod.azure.azexamples.items.PistolItem;
import mod.azure.azexamples.items.armors.DoomicornArmor;
import mod.azure.azexamples.items.gunwitharm.GunWithArmItem;
import mod.azure.azexamples.items.spawnegg.ExampleSpawnEggItem;

public final class ItemRegistry {

    public static Item PISTOL;

    public static Item PEACEMAKER;

    public static Item DOOMICORN_HELMET;

    public static Item DOOMICORN_CHESTPLATE;

    public static Item DOOMICORN_LEGGINGS;

    public static Item DOOMICORN_BOOTS;

    public static Item SPAWN_EGG;

    private static final int FIRST_ID = 17750;

    private ItemRegistry() {}

    public static void register(Configuration config) {
        PISTOL = register(new PistolItem(id(config, "pistol", 0)), "pistol");
        PEACEMAKER = register(new GunWithArmItem(id(config, "peacemaker", 1)), "peacemaker");
        DOOMICORN_HELMET = armor(config, 0, "doomicorn_helmet");
        DOOMICORN_CHESTPLATE = armor(config, 1, "doomicorn_chestplate");
        DOOMICORN_LEGGINGS = armor(config, 2, "doomicorn_leggings");
        DOOMICORN_BOOTS = armor(config, 3, "doomicorn_boots");
        SPAWN_EGG = register(new ExampleSpawnEggItem(id(config, "spawn_egg", 6)), "spawn_egg");
    }

    private static int id(Configuration config, String name, int offset) {
        return config.getItem(name, FIRST_ID + offset).getInt();
    }

    private static Item armor(Configuration config, int armorType, String name) {
        return register(new DoomicornArmor(id(config, name, 2 + armorType), armorType, name), name);
    }

    private static Item register(Item item, String name) {
        item.setUnlocalizedName(CommonStrings.MOD_ID + "." + name);
        item.setCreativeTab(AzExamplesTab.TAB);
        GameRegistry.registerItem(item, name);
        return item;
    }
}
