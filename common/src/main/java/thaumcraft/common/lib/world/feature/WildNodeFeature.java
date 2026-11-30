package thaumcraft.common.lib.world.feature;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.mojang.serialization.Codec;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.api.listeners.worldgen.node.NodeGenerationManager;
import thaumcraft.common.lib.world.feature.configuration.WildNodeConfiguration;

import java.util.IdentityHashMap;

import static thaumcraft.api.listeners.worldgen.node.NodeGenerationManager.createRandomNodeAt;

//im lazy for this part so if you want to make it structure you may have to make pr yourselves.
public class WildNodeFeature extends Feature<WildNodeConfiguration> {
    public WildNodeFeature(){
        this(WildNodeConfiguration.CODEC);
    }
    public WildNodeFeature(Codec<WildNodeConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<WildNodeConfiguration> featurePlaceContext) {
        var world = featurePlaceContext.level();
        var random = featurePlaceContext.random();
        var pos = featurePlaceContext.origin();
        var config = featurePlaceContext.config();
        ClassToInstanceMap<NodeGenContext> ctx = MutableClassToInstanceMap.create(new IdentityHashMap<>());
        ctx.putInstance(NodeGenContext.DefaultNodeGenContext.class,NodeGenContext.DefaultNodeGenContext.DEFAULT);

        return NodeGenerationManager.generateWildNodes(world, random, pos.getX() / 16, pos.getZ() / 16, config.auraGen, true,ctx);
    }

}
