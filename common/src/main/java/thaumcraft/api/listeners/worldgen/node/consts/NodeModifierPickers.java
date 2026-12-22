package thaumcraft.api.listeners.worldgen.node.consts;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.api.listeners.worldgen.node.listeners.NodeModifierPicker;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.common.config.Config;

public class NodeModifierPickers {

    public static final NodeModifierPicker DEFAULT_NODE_MODIFIER_PICKER = new NodeModifierPicker(0) {
        @Override
        
        public NodeModifier onPickingNodeModifier(WorldGenLevel world, BlockPos pos, RandomSource random, ClassToInstanceMap<NodeGenContext> contexts, @Nullable NodeModifier previous) {
            return defaultNodeModifierPicking(world, pos, random, contexts, previous);
        }
        //var defaultCtx = contexts.getInstance(NodeGenContext.DefaultNodeGenContext.class);
        //            if (defaultCtx == null) {
        //                defaultCtx = NodeGenContext.DefaultNodeGenContext.DEFAULT;
        //            }
        //            var silverwood = defaultCtx.silverwood;
        //            var eerie = defaultCtx.eerie;
        //            var small = defaultCtx.small;

        private static @Nullable NodeModifier defaultNodeModifierPicking(WorldGenLevel world, BlockPos pos, RandomSource random, ClassToInstanceMap<NodeGenContext> contexts, @Nullable NodeModifier previous) {
            if (random.nextInt(Config.specialNodeRarity / 2) == 0) {
                switch (random.nextInt(3)) {
                    case 0:
                        return NodeModifiers.BRIGHT;
                    case 1:
                        return NodeModifiers.PALE;
                    case 2:
                        return NodeModifiers.FADING;
                }
            }
            return null;
        }
    };
}
