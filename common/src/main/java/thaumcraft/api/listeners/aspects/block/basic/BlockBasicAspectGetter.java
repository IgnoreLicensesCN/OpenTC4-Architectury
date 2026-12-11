package thaumcraft.api.listeners.aspects.block.basic;

import com.linearity.annotations.Modifiable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;


public abstract class BlockBasicAspectGetter implements Comparable<BlockBasicAspectGetter> {
    public final int weight;
    public BlockBasicAspectGetter(int weight) {
        this.weight = weight;
    }
    public abstract @Unmodifiable UnmodifiableAspectList<Aspect> onGetBasicAspect(
            BlockState state,
            @Modifiable /*this is the result*/ UnmodifiableAspectList<Aspect> aspects
    );
    @Override
    public int compareTo(@NotNull BlockBasicAspectGetter o) {
        return Integer.compare(weight, o.weight);
    }
}
