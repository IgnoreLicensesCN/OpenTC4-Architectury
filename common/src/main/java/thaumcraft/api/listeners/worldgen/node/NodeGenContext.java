package thaumcraft.api.listeners.worldgen.node;

import lombok.AllArgsConstructor;
import lombok.Builder;

public interface NodeGenContext {

    @AllArgsConstructor
    @Builder
    final class DefaultNodeGenContext implements NodeGenContext {
        public static final DefaultNodeGenContext DEFAULT = new DefaultNodeGenContext(false, false, false);
        public static final DefaultNodeGenContext EERIE_GEN = new DefaultNodeGenContext(false, true, false);
        public static final DefaultNodeGenContext SILVERWOOD_GEN = new DefaultNodeGenContext(true, false, false);
        public static final DefaultNodeGenContext SMALL = new DefaultNodeGenContext(false, false, true);
        @Builder.Default
        public final boolean silverwood = false;
        @Builder.Default
        public final boolean eerie = false;
        @Builder.Default
        public final boolean small = false;
    }
}
