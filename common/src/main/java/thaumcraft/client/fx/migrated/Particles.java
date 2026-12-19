package thaumcraft.client.fx.migrated;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.fx.migrated.particles.FXDrop;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class Particles {
    @Deprecated(/*forRemoval = true,*/since = "wdym minecraft has already cut them")
    public static final TextureAtlasSprite PARTICLE_SPRITE = loadSprite(OpenTC4.MOD_ID, "misc/particles.png");
    public static final TextureAtlasSprite DROP112;
    public static final TextureAtlasSprite DROP113;
    public static final TextureAtlasSprite DROP114;

    public static final ResourceLocation LIGHTING_BOLT_LARGE = new ResourceLocation(OpenTC4.MOD_ID,"lighting_bolt_large");
    public static final ResourceLocation LIGHTING_BOLT_SMALL = new ResourceLocation(OpenTC4.MOD_ID,"lighting_bolt_small");
    public static final ResourceLocation WAND_RUNE = new ResourceLocation(OpenTC4.MOD_ID,"wand_rune");
    public static final ResourceLocation WAND_RUNE_R90 = new ResourceLocation(OpenTC4.MOD_ID,"wand_rune_r90");
    public static final ResourceLocation SPARK = new ResourceLocation(OpenTC4.MOD_ID,"spark");
    public static final ResourceLocation SMOKE_SPIRAL = new ResourceLocation(OpenTC4.MOD_ID,"spark");
    public static final ResourceLocation WISP = new ResourceLocation(OpenTC4.MOD_ID,"wisp");
    public static final ResourceLocation SPARKLE = new ResourceLocation(OpenTC4.MOD_ID,"sparkle");
    public static final ResourceLocation SCORCH = new ResourceLocation(OpenTC4.MOD_ID,"scorch");
    public static final ResourceLocation BUBBLE = new ResourceLocation(OpenTC4.MOD_ID,"bubble");
    public static final ResourceLocation NODE_BURST = new ResourceLocation(OpenTC4.MOD_ID,"node_burst");
    public static final ResourceLocation ESSENTIA_TRIAL = new ResourceLocation(OpenTC4.MOD_ID,"essentia_trial");
    public static final ResourceLocation SMOKE_TRAIL = new ResourceLocation(OpenTC4.MOD_ID,"smoke_trial");
    public static final ResourceLocation SWARM = new ResourceLocation(OpenTC4.MOD_ID,"swarm");
    public static final ResourceLocation VIS_SPARKLE = new ResourceLocation(OpenTC4.MOD_ID,"vis_sparkle");
    public static final ResourceLocation WISP_EG = new ResourceLocation(OpenTC4.MOD_ID,"wisp_eg");
    public static final List<ResourceLocation> PARTICLES;
    static {
        PARTICLES = List.of(
                LIGHTING_BOLT_LARGE,
                LIGHTING_BOLT_SMALL,
                WAND_RUNE,
                WAND_RUNE_R90,
                SPARK,
                SMOKE_SPIRAL,
                WISP,
                SPARKLE,
                SCORCH,
                BUBBLE,
                NODE_BURST,
                ESSENTIA_TRIAL,
                SMOKE_TRAIL,
                SWARM,
                VIS_SPARKLE,
                WISP_EG
        );
    }
    public static final List<ResourceLocation> HEMIS = new ArrayList<>();
    static {
        for (int i=0;i<=15;i++){
            HEMIS.add(new ResourceLocation(OpenTC4.MOD_ID,"hemis/hemis"+i));
        }
    }

    static {
        DROP112 = loadSprite( OpenTC4.MOD_ID, "particle/drop112.png");
        DROP113 = loadSprite( OpenTC4.MOD_ID, "particle/drop113.png");
        DROP114 = loadSprite(OpenTC4.MOD_ID, "particle/drop114.png");
    }

//    public static final DeferredRegister<ParticleType<?>> PARTICLES =
//            DeferredRegister.create(OpenTC4.MOD_ID, Registries.PARTICLE_TYPE);
//
//
//
//    public static class ParticleRegistrySuppliers {
//        public static final RegistrySupplier<SimpleParticleType> BLOCK_RUNES =
//                PARTICLES.opentc4$register("block_runes", () -> new SimpleParticleType(false){});
//        public static final RegistrySupplier<SimpleParticleType> BORE_PARTICLES =
//                PARTICLES.opentc4$register("bore_particles", () -> new SimpleParticleType(false){});
//        public static final RegistrySupplier<SimpleParticleType> BORE_SPARKLE =
//                PARTICLES.opentc4$register("bore_sparkle", () -> new SimpleParticleType(false){});
//        public static final RegistrySupplier<SimpleParticleType> BREAKING =
//                PARTICLES.opentc4$register("breaking", () -> new SimpleParticleType(false){});
//
//        public static final RegistrySupplier<SimpleParticleType> SPARKLE =
//                PARTICLES.opentc4$register("sparkle", () -> new SimpleParticleType(false){});
//    }


    @Contract("_, _ -> new")
    @Deprecated(since = "not suggested")
    public static @NotNull TextureAtlasSprite loadSprite(String modid, String path) {
        ResourceLocation rl = new ResourceLocation(modid, path);
        try (InputStream is = FXDrop.class.getClassLoader().getResourceAsStream("assets/"+modid+"/textures/"+path)) {
            if (is == null) throw new IOException("Cannot find resource: "+ modid +":" + path);
            NativeImage image = NativeImage.read(is);
            FrameSize frameSize = new FrameSize(image.getWidth(), image.getHeight());
            SpriteContents spriteContents = new SpriteContents(
                    rl,
                    frameSize,
                    image,
                    AnimationMetadataSection.EMPTY
            );
            return new TextureAtlasSprite(rl, spriteContents, image.getWidth(), image.getHeight(), 0, 0){};
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void init() {
        //opentc4$register?go f**k off! we new particles then just add to particleEngine.
//        PARTICLES.opentc4$register();

    }
}
