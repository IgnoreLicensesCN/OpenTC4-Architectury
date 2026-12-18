package thaumcraft.client.fx.migrated.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;

import static thaumcraft.client.fx.migrated.Particles.SPARK;

public class FXThaumcraftSpark extends FXGeneric{
    public FXThaumcraftSpark(
            ClientLevel world,
            double x, double y, double z, double xx,
            double yy, double zz
    ) {
        super(world, x, y, z, xx, yy, zz);
    }
    protected ResourceLocation setupParticleType() {
        return SPARK;
    }
}
