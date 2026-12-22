package thaumcraft.api.listeners.aspects.fluid.basic;

import com.linearity.annotations.Modifiable;
import lombok.AllArgsConstructor;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
public enum FluidBasicAspectGetters {
    FLUID_BASIC(new FluidBasicAspectGetter(0) {
        @Override
        public @Unmodifiable UnmodifiableAspectList<Aspect> onGetBasicAspect(
                FluidState state,
                @Modifiable UnmodifiableAspectList<Aspect> aspects
        ) {
            return getFluidBasic(state,aspects);
        }
    });
    public final FluidBasicAspectGetter listener;

    public static UnmodifiableAspectList<Aspect> getFluidBasic(FluidState fstate, UnmodifiableAspectList<Aspect> result) {

        if (!fstate.isEmpty()) {
            var type = fstate.getType();
            result = result.addAllAsNew(FLUID_ESSENTIA.getOrDefault(
                    type,
                    UnmodifiableAspectList.of()
            ));
        }
        return result;
    }

    private static final Map<Fluid, UnmodifiableAspectList<Aspect>> FLUID_ESSENTIA =
            new HashMap<>();

    public static void onDatapackReload() {
        FLUID_ESSENTIA.clear();
        registerFluidEssentia();
    }

    private static void registerFluidEssentia() {
        FLUID_ESSENTIA.put(Fluids.WATER, UnmodifiableAspectList.of(Aspects.WATER, 4));
        FLUID_ESSENTIA.put(Fluids.FLOWING_WATER, UnmodifiableAspectList.of(Aspects.WATER, 4));
        FLUID_ESSENTIA.put(
                Fluids.LAVA,
                UnmodifiableAspectList.of(Aspects.FIRE, 3, Aspects.EARTH, 1)
        );
        FLUID_ESSENTIA.put(
                Fluids.FLOWING_LAVA,
                UnmodifiableAspectList.of(Aspects.FIRE, 3, Aspects.EARTH, 1)
        );
    }

    public static void init() {

    }
}
