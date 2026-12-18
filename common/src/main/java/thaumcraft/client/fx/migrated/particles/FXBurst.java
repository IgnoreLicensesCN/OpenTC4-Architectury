package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;
import static thaumcraft.client.fx.migrated.Particles.NODE_BURST;


public class FXBurst extends ThaumcraftParticle {
    public FXBurst(ClientLevel world, double d, double d1, double d2, float f) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.rCol = 1.0F;
        this.gCol = 1.0F;
        this.bCol = 1.0F;
        this.gravity = 0.0F;
        this.xd = this.yd = this.zd = 0.0F;
        this.quadSize *= f;
        this.lifetime = 31;
        this.hasPhysics = true;
        this.setSize(0.01F, 0.01F);
    }


    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        }

    }
    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        switchSpriteWithPercent(NODE_BURST,(this.age+partialTicks)/32F);

        this.alpha = 1;
        renderAtCurrentPos(buffer,camera,partialTicks,quadSize);
    }
}
