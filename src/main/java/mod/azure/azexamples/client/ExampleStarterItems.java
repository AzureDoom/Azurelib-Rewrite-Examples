package mod.azure.azexamples.client;

import mod.azure.azurelib.platform.mc.Mc;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.mob.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

import mod.azure.azexamples.platform.ExMc;
import mod.azure.azexamples.registry.ItemRegistry;

public final class ExampleStarterItems {

    private static final int NEW_WORLD_TICKS = 100;

    private static final int SPAWN_EGG_COUNT = 16;

    private static final int STARGATE_COUNT = 4;

    private static WeakReference<World> lastWorld = new WeakReference<>(null);

    private static boolean keyWasDown;

    private ExampleStarterItems() {
        throw new UnsupportedOperationException();
    }

    public static void tick(Minecraft minecraft) {
        boolean keyDown = Keyboard.isCreated() && Keyboard.isKeyDown(Keyboard.KEY_F7);
        boolean keyPressed = keyDown && !keyWasDown && minecraft.screen == null;
        keyWasDown = keyDown;

        PlayerEntity player = minecraft.player;
        World world = player == null ? null : Mc.world(player);

        if (world == null || Mc.isClientSide(world)) {
            return;
        }

        boolean entered = lastWorld.get() != world;

        if (entered) {
            lastWorld = new WeakReference<>(world);
        }

        if (keyPressed || entered && Mc.time(world) < NEW_WORLD_TICKS) {
            giveMissing(player);
        }
    }

    private static void giveMissing(PlayerEntity player) {
        for (Map.Entry<Item, Integer> entry : items().entrySet()) {
            if (!has(player, entry.getKey())) {
                player.inventory.addItem(new ItemStack(Mc.itemId(entry.getKey()), entry.getValue()));
            }
        }
    }

    private static Map<Item, Integer> items() {
        Map<Item, Integer> items = new LinkedHashMap<>();
        items.put(ItemRegistry.PISTOL, 1);
        items.put(ItemRegistry.PEACEMAKER, 1);
        items.put(ExMc.diamondSword(), 1);
        items.put(ItemRegistry.STARGATE, STARGATE_COUNT);
        items.put(ItemRegistry.DOOMICORN_HELMET, 1);
        items.put(ItemRegistry.DOOMICORN_CHESTPLATE, 1);
        items.put(ItemRegistry.DOOMICORN_LEGGINGS, 1);
        items.put(ItemRegistry.DOOMICORN_BOOTS, 1);
        items.put(ExMc.diamondHelmet(), 1);
        items.put(ExMc.diamondChestplate(), 1);
        items.put(ExMc.diamondLeggings(), 1);
        items.put(ExMc.diamondBoots(), 1);

        for (Item egg : ItemRegistry.SPAWN_EGGS.values()) {
            items.put(egg, SPAWN_EGG_COUNT);
        }

        return items;
    }

    private static boolean has(PlayerEntity player, Item item) {
        return has(player.inventory.items, item) || has(player.inventory.armor, item);
    }

    private static boolean has(ItemStack[] stacks, Item item) {
        for (ItemStack stack : stacks) {
            if (stack != null && Mc.item(stack) == item) {
                return true;
            }
        }

        return false;
    }
}
