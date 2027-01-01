package mod.azure.azexamples.items.armors;

import net.minecraft.item.EnumArmorMaterial;
import mod.azure.azexamples.CommonStrings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/**
 * Diamond stats. {@link #onArmorTickUpdate} is Forge's per-tick hook for worn armor.
 */
public class DoomicornArmor extends ItemArmor {

    private final DoomicornArmorAnimationDispatcher dispatcher;

    /**
     * @param id        item id, from the config
     * @param armorType 0 helmet, 1 chestplate, 2 leggings, 3 boots
     * @param icon      icon texture under {@code textures/items}
     */
    public DoomicornArmor(int id, int armorType, String icon) {
        super(id, EnumArmorMaterial.DIAMOND, 3, armorType);
        this.setTextureName(CommonStrings.MOD_ID + ":" + icon);
        this.setMaxStackSize(1);
        this.dispatcher = new DoomicornArmorAnimationDispatcher();
    }

    @Override
    public void onArmorTickUpdate(World world, EntityPlayer player, ItemStack itemStack) {
        if (!world.isRemote) {
            dispatcher.serverIdle(player, itemStack);
        }
    }
}
