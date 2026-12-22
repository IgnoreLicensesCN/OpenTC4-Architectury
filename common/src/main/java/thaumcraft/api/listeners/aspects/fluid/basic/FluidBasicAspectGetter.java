package thaumcraft.api.listeners.aspects.fluid.basic;

import com.linearity.annotations.Modifiable;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;


public abstract class FluidBasicAspectGetter implements Comparable<FluidBasicAspectGetter> {
    public final int weight;

    public FluidBasicAspectGetter(int weight) {
        this.weight = weight;
    }

    public abstract @Unmodifiable UnmodifiableAspectList<Aspect> onGetBasicAspect(
            FluidState state,
            @Modifiable /*this is the result*/ UnmodifiableAspectList<Aspect> aspects
    );

    @Override
    public int compareTo(@NotNull FluidBasicAspectGetter o) {
        return Integer.compare(weight, o.weight);
    }
}
