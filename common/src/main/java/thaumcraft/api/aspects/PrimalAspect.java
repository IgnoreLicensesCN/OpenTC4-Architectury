package thaumcraft.api.aspects;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.aspect.IAspectReducibleToPrimal;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.Objects;

import static thaumcraft.api.aspects.Aspects.PRIMAL_ASPECTS;

public class PrimalAspect extends Aspect implements IAspectReducibleToPrimal {
    public static final Codec<PrimalAspect> CODEC = AspectResourceLocation.CODEC.xmap(
            PRIMAL_ASPECTS::get,
            PrimalAspect::getAspectKey
    );
    public static final PrimalAspect EMPTY = new PrimalAspect(
            AspectResourceLocation.of(OpenTC4.MOD_ID,"empty_primal"),
            0x000000,
            1,
            true
    ){
        @Override
        public boolean isEmpty() {
            return true;
        }
    };

    public final @NotNull String chatcolor;//maybe should be removed?

    /**
     * Shortcut constructor I use for the primal aspects -
     * you shouldn't use this as making your own primal aspects will break all the things.
     * --azanor
     * .
     * no,you can do that.
     * but tc4's own aspect in wand may not add your aspects
     * and many compatibility issue you have to fix.
     * TODO:[maybe wont finished]easier to add new primal aspect
     */
    public PrimalAspect(AspectResourceLocation tag, @RGBColor int color, @NotNull String chatcolor, int blend) {
        super(tag,color, blend);
        this.chatcolor = chatcolor;
        PRIMAL_ASPECTS.put(tag,this);
    }

    @SuppressWarnings("unused")
    private PrimalAspect(@NotNull AspectResourceLocation aspectKey, @RGBColor int color, int blend, boolean noRegisterArg) {
        super(aspectKey,color,blend,noRegisterArg);
        this.chatcolor = "0";
    }

//    @Override
//    public String toString() {
//        return "PrimalAspect{" +
//                "chatcolor='" + chatcolor + '\'' +
//                ", aspectKey=" + aspectKey +
//                ", color=" + color +
//                ", blend=" + blend +
//                '}';
//    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PrimalAspect that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(chatcolor, that.chatcolor);
    }

    @Override
    public boolean hasDiscoveredBy(LivingEntity living) {
        return true;
    }

    @Override
    public @Unmodifiable @NotNull AspectList<PrimalAspect> reduceToPrimal(boolean merge) {
        return UnmodifiableAspectList.of(this);
    }
}
