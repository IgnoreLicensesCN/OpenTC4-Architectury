package thaumcraft.api.listeners.worldgen.node;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.core.BlockPos;

public class PickNodeCoordinateContext {
    public PickNodeCoordinateContext(BlockPos pos,ClassToInstanceMap<NodeGenContext> contexts) {
        this.pos = pos;
        this.contexts = contexts;
    }

    public final BlockPos pos;
    public final ClassToInstanceMap<NodeGenContext> contexts;

}
