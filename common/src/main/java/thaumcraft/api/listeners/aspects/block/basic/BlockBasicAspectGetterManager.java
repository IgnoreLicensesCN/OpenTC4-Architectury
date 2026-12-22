package thaumcraft.api.listeners.aspects.block.basic;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

public class BlockBasicAspectGetterManager {

    public static final ListenerManager<BlockBasicAspectGetter> BLOCK_BASIC_ASPECT_GETTERS =
            new ListenerManager<>();

    static {
        for (var e : BlockBasicAspectGetters.values()) {
            BLOCK_BASIC_ASPECT_GETTERS.registerListener(e.listener);
        }
    }

    //TODO:BlockState bonus aspects
    public static UnmodifiableAspectList<Aspect> getAspectsForBlock(BlockState state) {
        var result = UnmodifiableAspectList.of();
        for (var getter : BLOCK_BASIC_ASPECT_GETTERS.getListeners()) {
            result = getter.onGetBasicAspect(state, result);
        }
        return result;
    }

    public static void init() {
        BlockBasicAspectGetters.init();
    }

}
