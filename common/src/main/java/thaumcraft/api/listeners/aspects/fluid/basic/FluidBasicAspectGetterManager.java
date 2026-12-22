package thaumcraft.api.listeners.aspects.fluid.basic;


import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.level.material.FluidState;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

public class FluidBasicAspectGetterManager {

    public static final ListenerManager<FluidBasicAspectGetter> FLUID_BASIC_ASPECT_GETTERS = new ListenerManager<>();

    static {
        for (var e : FluidBasicAspectGetters.values()) {
            FLUID_BASIC_ASPECT_GETTERS.registerListener(e.listener);
        }
    }

    public static UnmodifiableAspectList<Aspect> getAspectsForFluid(FluidState state) {
        var result = UnmodifiableAspectList.of();
        for (var getter : FLUID_BASIC_ASPECT_GETTERS.getListeners()) {
            result = getter.onGetBasicAspect(state, result);
        }
        return result;
    }

    public static void init(){
        FluidBasicAspectGetters.init();
    }
}
