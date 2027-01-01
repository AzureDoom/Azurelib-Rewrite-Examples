package mod.azure.azexamples.client;

import mod.azure.azurelib.platform.mc.Mc;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.mob.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import mod.azure.azexamples.items.armors.DoomicornArmor;
import mod.azure.azexamples.items.diamondreplace.armor.DiamondArmorAnimationDispatcher;
import mod.azure.azexamples.platform.ExMc;

public final class ExampleArmorTicker {

    private static final DiamondArmorAnimationDispatcher DIAMOND = new DiamondArmorAnimationDispatcher();

    private ExampleArmorTicker() {
        throw new UnsupportedOperationException();
    }

    public static void tick(Minecraft minecraft) {
        PlayerEntity player = minecraft.player;

        if (player == null || Mc.world(player) == null || Mc.isClientSide(Mc.world(player))) {
            return;
        }

        for (int i = 0; i < 4; i++) {
            ItemStack stack = Mc.armor(player, i);

            if (stack != null && Mc.item(stack) instanceof DoomicornArmor) {
                ((DoomicornArmor) Mc.item(stack)).armorTick(player, stack);
            }
        }

        ItemStack chest = Mc.armor(player, 2);

        if (chest != null && Mc.item(chest) == ExMc.diamondChestplate()) {
            DIAMOND.serverIdleArmor(player, chest);
        }
    }
}
