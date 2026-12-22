package thaumcraft.api.listeners.worldgen.node;

import com.google.common.collect.ClassToInstanceMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import thaumcraft.api.aspects.*;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.listeners.worldgen.node.listeners.*;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.api.nodes.types.NodeTypes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static thaumcraft.api.listeners.worldgen.node.consts.CreateNodeListeners.DEFAULT_NODE_CREATOR;
import static thaumcraft.api.listeners.worldgen.node.consts.DoGenerateConditions.*;
import static thaumcraft.api.listeners.worldgen.node.consts.NodeAspectGenerators.DEFAULT_ASPECT_GENERATOR;
import static thaumcraft.api.listeners.worldgen.node.consts.NodeCoordinatesPickers.defaultPicker;
import static thaumcraft.api.listeners.worldgen.node.consts.NodeModifierPickers.DEFAULT_NODE_MODIFIER_PICKER;
import static thaumcraft.api.listeners.worldgen.node.consts.NodeTypePickers.DEFAULT_NODE_TYPE_PICKER;

public class NodeGenerationManager {
    public static List<Aspect> basicAspects = new ArrayList<>();
    public static List<Aspect> complexAspects = new ArrayList<>();

    public static final ListenerManager<DoGenerateCondition> doGenerateConditionsManager = new ListenerManager<>();
    public static final ListenerManager<PickNodeCoordinatesListener> pickNodeCoordinatesListenerManager = new ListenerManager<>();
    public static final ListenerManager<NodeTypePicker> nodeTypePickerManager = new ListenerManager<>();
    public static final ListenerManager<NodeModifierPicker> nodeModifierPickerManager = new ListenerManager<>();
    public static final ListenerManager<NodeAspectGenerator> nodeAspectGeneratorManager = new ListenerManager<>();
    public static final ListenerManager<CreateNodeListener> createNodeListenerManager = new ListenerManager<>();

    public static void init() {
        doGenerateConditionsManager.registerListener(ConfigCondition);
        doGenerateConditionsManager.registerListener(ConfigRandomCondition);
        doGenerateConditionsManager.registerListener(AuraGenChecker);

        pickNodeCoordinatesListenerManager.registerListener(defaultPicker);

        nodeTypePickerManager.registerListener(DEFAULT_NODE_TYPE_PICKER);

        nodeModifierPickerManager.registerListener(DEFAULT_NODE_MODIFIER_PICKER);

        nodeAspectGeneratorManager.registerListener(DEFAULT_ASPECT_GENERATOR);

        createNodeListenerManager.registerListener(DEFAULT_NODE_CREATOR);
    }

    /**
     * will be called when generating nodes
     */
    public static boolean generateWildNodes(WorldGenLevel world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen, ClassToInstanceMap<NodeGenContext> contexts) {

        List<PickNodeCoordinateContext> expectingNodeLocations = new ArrayList<>();
        if (!checkGenerationConditions(world, random, chunkX, chunkZ, auraGen, newGen, contexts, expectingNodeLocations)) {
            return false;
        }

        for (PickNodeCoordinateContext node : expectingNodeLocations) {
            createRandomNodeAt(world, node.pos, random, node.contexts);
        }
        return true;

    }
    public static boolean generateWildNodes(Level world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen, ClassToInstanceMap<NodeGenContext> contexts) {

        List<PickNodeCoordinateContext> expectingNodeLocations = new ArrayList<>();
        if (!checkGenerationConditions(world, random, chunkX, chunkZ, auraGen, newGen, contexts, expectingNodeLocations)) {
            return false;
        }
        for (PickNodeCoordinateContext node : expectingNodeLocations) {
            createRandomNodeAt(world, node.pos, random, node.contexts);
        }
        return true;

    }

    private static boolean checkGenerationConditions(LevelAccessor world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen, ClassToInstanceMap<NodeGenContext> contexts, List<PickNodeCoordinateContext> expectingNodeLocations) {
        for (DoGenerateCondition condition : doGenerateConditionsManager.getListeners()) {
            if (!condition.check(world, random, chunkX, chunkZ, auraGen, newGen)) {
                return false;
            }
        }

        for (PickNodeCoordinatesListener listener : pickNodeCoordinatesListenerManager.getListeners()) {
            expectingNodeLocations.addAll(Arrays.asList(listener.pickNodeCoordinates(world, random, chunkX, chunkZ, auraGen, newGen, contexts)));
        }

        if (expectingNodeLocations.isEmpty()) {
            return false;
        }
        return true;
    }

    public static void tryInitAspects(){
        if (basicAspects.isEmpty()) {
            for (Aspect as : Aspects.ALL_ASPECTS.values()) {
                if (as instanceof CompoundAspect) {
                    complexAspects.add(as);
                } else if (as instanceof PrimalAspect){
                    basicAspects.add(as);
                }
            }
        }
    }
    public static void createRandomNodeAt(Level world, BlockPos pos, RandomSource random, ClassToInstanceMap<NodeGenContext> contexts) {
        tryInitAspects();
        NodeType type = NodeTypes.NORMAL;
        for (NodeTypePicker picker : nodeTypePickerManager.getListeners()) {
            type = picker.onPickingNodeType(world, pos, random, contexts, type);
        }

        NodeModifier modifier = null;
        for (NodeModifierPicker picker : nodeModifierPickerManager.getListeners()) {
            modifier = picker.onPickingNodeModifier(world, pos, random, contexts, modifier);
        }

        AspectList<Aspect> nodeAspects = new LinkedHashAspectList<>();
        for (NodeAspectGenerator generator : nodeAspectGeneratorManager.getListeners()) {
            nodeAspects = generator.getNodeAspects(world, pos, random, contexts,nodeAspects, type,modifier);
        }

        createNodeAt(world,new CreateNodeContext(type,modifier,pos,nodeAspects));
    }

    public static void createRandomNodeAt(WorldGenLevel world, BlockPos pos, RandomSource random, ClassToInstanceMap<NodeGenContext> contexts) {
        tryInitAspects();
        NodeType type = NodeTypes.NORMAL;
        for (NodeTypePicker picker : nodeTypePickerManager.getListeners()) {
            type = picker.onPickingNodeType(world, pos, random, contexts, type);
        }

        NodeModifier modifier = null;
        for (NodeModifierPicker picker : nodeModifierPickerManager.getListeners()) {
            modifier = picker.onPickingNodeModifier(world, pos, random, contexts, modifier);
        }

        AspectList<Aspect>nodeAspects = new LinkedHashAspectList<>();
        for (NodeAspectGenerator generator : nodeAspectGeneratorManager.getListeners()) {
            nodeAspects = generator.getNodeAspects(world, pos, random, contexts,nodeAspects, type,modifier);
        }

        createNodeAt(world,new CreateNodeContext(type,modifier,pos,nodeAspects));
    }

    public static void createNodeAt(Level world,CreateNodeContext context) {
        for (CreateNodeListener listener : createNodeListenerManager.getListeners()) {
            if (listener.onCreateNode(world, context)) {
                break;
            }
        }
    }
    public static void createNodeAt(WorldGenLevel world, CreateNodeContext context) {
        for (CreateNodeListener listener : createNodeListenerManager.getListeners()) {
            if (listener.onCreateNode(world, context)) {
                break;
            }
        }
    }
}
