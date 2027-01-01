package mod.azure.azexamples.registry;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraftforge.common.Configuration;

import mod.azure.azexamples.CommonStrings;
import mod.azure.azexamples.blocks.StargateBlock;
import mod.azure.azexamples.blocks.StargateBlockItem;
import mod.azure.azexamples.blocks.blockentity.StargateBlockEntity;

public final class BlockRegistry {

    public static StargateBlock STARGATE;

    private BlockRegistry() {}

    public static void register(Configuration config) {
        STARGATE = new StargateBlock(config.getBlock("stargate", 2750).getInt());
        STARGATE.setUnlocalizedName(CommonStrings.MOD_ID + ".stargate");
        STARGATE.setCreativeTab(AzExamplesTab.TAB);
        GameRegistry.registerBlock(STARGATE, StargateBlockItem.class, "stargate");
        GameRegistry.registerTileEntity(StargateBlockEntity.class, CommonStrings.MOD_ID + ":stargate_block_entity");
    }

    /** The stargate's {@link StargateBlockItem}, created by Forge when the block is registered. */
    public static Item stargateItem() {
        return Item.itemsList[STARGATE.blockID];
    }
}
