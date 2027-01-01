package mod.azure.azexamples.events;

import cpw.mods.fml.common.ITickHandler;
import cpw.mods.fml.common.TickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.EnumSet;

import mod.azure.azexamples.items.diamondreplace.armor.DiamondArmorAnimationDispatcher;

/**
 * Plays the replacement chestplate's animation while a diamond chestplate is worn.
 */
public final class DiamondArmorEvents implements ITickHandler {

    private static final DiamondArmorAnimationDispatcher DISPATCHER = new DiamondArmorAnimationDispatcher();

    @Override
    public void tickStart(EnumSet<TickType> type, Object... tickData) {}

    @Override
    public void tickEnd(EnumSet<TickType> type, Object... tickData) {
        EntityPlayer player = (EntityPlayer) tickData[0];

        if (player.worldObj.isRemote) {
            return;
        }

        // getCurrentArmor: 0 boots, 1 leggings, 2 chestplate, 3 helmet
        ItemStack chest = player.getCurrentArmor(2);

        if (chest != null && chest.getItem() == Item.plateDiamond) {
            DISPATCHER.serverIdleArmor(player, chest);
        }
    }

    @Override
    public EnumSet<TickType> ticks() {
        return EnumSet.of(TickType.PLAYER);
    }

    @Override
    public String getLabel() {
        return "AzureLib Examples diamond armor";
    }
}
