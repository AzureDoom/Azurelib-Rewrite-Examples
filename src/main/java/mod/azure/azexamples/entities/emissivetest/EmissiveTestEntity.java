package mod.azure.azexamples.entities.emissivetest;

import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;

/** Stationary panels for comparing static and animated grayscale emission. */
public class EmissiveTestEntity extends EntityLiving {

    public EmissiveTestEntity(World world) {
        super(world);
        this.setSize(1.5F, 1.1F);
        this.setNoAI(true);
    }

    public static class Animated extends EmissiveTestEntity {

        public Animated(World world) {
            super(world);
        }
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }
}
