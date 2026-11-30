package thaumcraft.api.listeners.worldgen.node.listeners;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.api.listeners.worldgen.node.PickNodeCoordinateContext;


public abstract class PickNodeCoordinatesListener implements Comparable<PickNodeCoordinatesListener> {
    @Override
    public int compareTo(PickNodeCoordinatesListener o) {
        return Integer.compare(this.priority, o.priority);
    }

    public final int priority;
    public PickNodeCoordinatesListener(int priority) {
        this.priority = priority;
    }

    public abstract PickNodeCoordinateContext[] pickNodeCoordinates(LevelAccessor world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen, ClassToInstanceMap<NodeGenContext> contexts);

}
