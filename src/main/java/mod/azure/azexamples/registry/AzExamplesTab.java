package mod.azure.azexamples.registry;

import net.minecraft.creativetab.CreativeTabs;

import mod.azure.azexamples.CommonStrings;

public final class AzExamplesTab {

    public static final CreativeTabs TAB = new CreativeTabs(CommonStrings.CREATIVE_TAB) {

        @Override
        public int getTabIconItemIndex() {
            return BlockRegistry.STARGATE.blockID;
        }
    };

    private AzExamplesTab() {}
}
