package thaumcraft.api.listeners.worldgen.node.consts;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.api.listeners.worldgen.node.listeners.NodeTypePicker;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.common.config.Config;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeTags;


public class NodeTypePickers {
    public static final NodeTypePicker DEFAULT_NODE_TYPE_PICKER = new NodeTypePicker(0) {
        
        @Override
        public NodeType onPickingNodeType(LevelAccessor world, BlockPos pos, RandomSource random,
                                          ClassToInstanceMap<NodeGenContext> contexts, NodeType previous) {
            return defaultPicking(world, pos, random, contexts, previous);
        }
    };

    public static NodeType defaultPicking(LevelAccessor world, BlockPos pos, RandomSource random, ClassToInstanceMap<NodeGenContext> contexts, NodeType previous) {
        var defaultCtx = contexts.getInstance(NodeGenContext.DefaultNodeGenContext.class);
        if (defaultCtx == null) {
            defaultCtx = NodeGenContext.DefaultNodeGenContext.DEFAULT;
        }
        var silverwood = defaultCtx.silverwood;
        var eerie = defaultCtx.eerie;
        NodeType type = previous;
        if (silverwood) {
            type = NodeTypes.PURE;
        } else if (eerie) {
            type = NodeTypes.DARK;
        } else if (random.nextInt(Config.specialNodeRarity) == 0) {
            type = switch (random.nextInt(10)) {
                case 0, 1, 2 -> NodeTypes.DARK;
                case 3, 4, 5 -> NodeTypes.UNSTABLE;
                case 6, 7, 8 -> NodeTypes.PURE;
                case 9 -> NodeTypes.HUNGRY;
                default -> type;
            };
        }
//            BiomeGenBase bg = world.getBiomeGenForCoords(x, z);
        Holder<Biome> biome = world.getBiome(pos);
        if (type != NodeTypes.PURE && biome.is(ThaumcraftBiomeTags.TAINTED)) {
            if (random.nextBoolean()) {
                type = NodeTypes.TAINTED;
            }
        }
        return type;
    }
}
