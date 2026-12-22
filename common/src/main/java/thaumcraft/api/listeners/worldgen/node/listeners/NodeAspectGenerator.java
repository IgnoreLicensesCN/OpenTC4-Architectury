package thaumcraft.api.listeners.worldgen.node.listeners;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.types.NodeType;


public abstract class NodeAspectGenerator implements Comparable<NodeAspectGenerator> {
    public final int priority;

    public NodeAspectGenerator(int priority) {
        this.priority = priority;
    }

    @Override
    public int compareTo(NodeAspectGenerator o) {
        return Integer.compare(priority, o.priority);
    }

    public AspectList<Aspect> getNodeAspects(Level world,
                                             BlockPos pos,
                                             RandomSource random,
                                             ClassToInstanceMap<NodeGenContext> contexts,
                                             AspectList<Aspect> previous,
                                             NodeType type,
                                             @Nullable NodeModifier modifier) {
        return getNodeAspects((WorldGenLevel) world, pos, random, contexts, previous, type, modifier);
    }

    public abstract AspectList<Aspect> getNodeAspects(WorldGenLevel world,
                                              BlockPos pos,
                                              RandomSource random,
                                                      ClassToInstanceMap<NodeGenContext> contexts,
                                              AspectList<Aspect> previous,
                                              NodeType type,
                                              @Nullable NodeModifier modifier);
}
