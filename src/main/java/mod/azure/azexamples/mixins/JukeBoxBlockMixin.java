package mod.azure.azexamples.mixins;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockJukeBox;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Hands the jukebox's visuals over to the AzureLib tile entity renderer ({@code JukeboxResonatorRenderer}): the block
 * itself draws nothing, and it stops being an opaque cube so neighbouring blocks keep their faces and light reaches the
 * resonator. In the common mixin list because light opacity matters on the server too.
 */
@Mixin(BlockJukeBox.class)
public abstract class JukeBoxBlockMixin extends BlockContainer {

    protected JukeBoxBlockMixin(int id, Material material) {
        super(id, material);
    }

    /**
     * -1 means the block itself draws nothing; only the tile entity renderer does.
     */
    @Override
    public int getRenderType() {
        return -1;
    }

    /**
     * BlockJukeBox doesn't override this, so the mixin adds the override rather than injecting into it.
     */
    @Override
    public boolean isOpaqueCube() {
        return false;
    }
}
