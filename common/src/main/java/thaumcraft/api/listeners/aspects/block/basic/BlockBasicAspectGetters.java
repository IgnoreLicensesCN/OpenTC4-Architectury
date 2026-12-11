package thaumcraft.api.listeners.aspects.block.basic;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.ApiStatus;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

import java.util.HashMap;
import java.util.Map;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;

public enum BlockBasicAspectGetters {
    BLOCK_BASIC(
            new BlockBasicAspectGetter(0) {
                @Override
                public UnmodifiableAspectList<Aspect> onGetBasicAspect(BlockState state, UnmodifiableAspectList<Aspect> aspects) {
                    return onBlockBasic(state,aspects);
                }
            }
    ),
    ;

    private static UnmodifiableAspectList<Aspect> onBlockBasic(BlockState state, UnmodifiableAspectList<Aspect> aspects) {
        var result = UnmodifiableAspectList.of();
        var fstate = state.getFluidState();
        if (!fstate.isEmpty()){
            var type = state.getFluidState().getType();
            result = result.addAllAsNew(FLUID_ESSENTIA.getOrDefault(type,UnmodifiableAspectList.of()));
        }
        return result.addAllAsNew(BLOCK_ESSENTIA.getOrDefault(state.getBlock(),UnmodifiableAspectList.of()));
    }
    public final BlockBasicAspectGetter listener;
    BlockBasicAspectGetters(BlockBasicAspectGetter listener) {
        this.listener = listener;
    }


    public static void init(){

    }
    private static final Map<Fluid, AspectList<Aspect>> FLUID_ESSENTIA = new HashMap<>();
    private static final Map<Block, AspectList<Aspect>> BLOCK_ESSENTIA = new HashMap<>();
    public static void onDatapackReload(){
        FLUID_ESSENTIA.clear();
        registerFluidEssentia();
        registerBlockEssentia();
    }
    private static void registerBlockEssentia(){
        BLOCK_ESSENTIA.put(Blocks.FIRE, UnmodifiableAspectList.of(Aspects.FIRE, 4));
        BLOCK_ESSENTIA.put(Blocks.NETHER_PORTAL, UnmodifiableAspectList.of(Aspects.FIRE, 4,Aspects.TRAVEL, 4));
        BLOCK_ESSENTIA.put(Blocks.END_PORTAL, UnmodifiableAspectList.of(Aspects.ELDRITCH, 4,Aspects.TRAVEL, 4));
        BLOCK_ESSENTIA.put(Blocks.END_GATEWAY, UnmodifiableAspectList.of(Aspects.ELDRITCH, 4,Aspects.TRAVEL, 4));
        BLOCK_ESSENTIA.put(GLIMMER_OF_LIGHT(), UnmodifiableAspectList.of(Aspects.LIGHT,1));
        AspectList<Aspect> advAlcFurnaceEssentia = UnmodifiableAspectList.of(Aspects.MAGIC, 8,Aspects.WATER, 8, Aspects.CRAFT, 8);
        BLOCK_ESSENTIA.put(ADVANCED_ALCHEMICAL_FURNACE_ALEMBIC(),advAlcFurnaceEssentia);
        BLOCK_ESSENTIA.put(ADVANCED_ALCHEMICAL_FURNACE_BASE(),advAlcFurnaceEssentia);
        BLOCK_ESSENTIA.put(ADVANCED_ALCHEMICAL_FURNACE_BASE_CORNER(),advAlcFurnaceEssentia);
        BLOCK_ESSENTIA.put(ADVANCED_ALCHEMICAL_FURNACE_NOZZLE(),advAlcFurnaceEssentia);
        BLOCK_ESSENTIA.put(ADVANCED_ALCHEMICAL_FURNACE_UPPER_FENCE(),advAlcFurnaceEssentia);
        BLOCK_ESSENTIA.put((ELDRITCH_ALTAR()),
                UnmodifiableAspectList.of(Aspects.VOID, 8, Aspects.ELDRITCH, 8, Aspects.SENSES, 4));
        BLOCK_ESSENTIA.put(
                (ELDRITCH_PORTAL()),
                UnmodifiableAspectList.of(Aspects.VOID, 8, Aspects.ELDRITCH, 8, Aspects.TRAVEL, 8)
        );
        BLOCK_ESSENTIA.put(
                ELDRITCH_CAPSTONE(),
                UnmodifiableAspectList.of(Aspects.VOID, 4, Aspects.ELDRITCH, 4)
        );
    }
    private static void registerFluidEssentia(){
        FLUID_ESSENTIA.put(Fluids.WATER,UnmodifiableAspectList.of(Aspects.WATER,4));
        FLUID_ESSENTIA.put(Fluids.FLOWING_WATER,UnmodifiableAspectList.of(Aspects.WATER,4));
        FLUID_ESSENTIA.put(Fluids.LAVA,UnmodifiableAspectList.of(Aspects.FIRE,3,Aspects.EARTH,1));
        FLUID_ESSENTIA.put(Fluids.FLOWING_LAVA,UnmodifiableAspectList.of(Aspects.FIRE,3,Aspects.EARTH,1));
    }
}
