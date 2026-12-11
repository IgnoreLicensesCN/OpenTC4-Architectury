package thaumcraft.api.listeners.aspects.entity.basic;

import com.linearity.annotations.Modifiable;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;


public abstract class EntityBasicAspectGetter implements Comparable<EntityBasicAspectGetter> {
    public final int weight;
    public EntityBasicAspectGetter(int weight) {
        this.weight = weight;
    }
    public abstract @Unmodifiable UnmodifiableAspectList<Aspect> onGetBasicAspect(
            Entity entityToGetAspect,
            @Modifiable /*this is the result*/ UnmodifiableAspectList<Aspect> aspects
    );
    @Override
    public int compareTo(@NotNull EntityBasicAspectGetter o) {
        return Integer.compare(weight, o.weight);
    }
}
