package com.linearity.opentc4.recipeclean.blockmatch;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Objects;

//if put null into properties,any value for this property will consider true
//blockState being matched must have all property in map but state property count no need to equals to property count
public class BlockMatcherWithPropertyNotStrict implements IBlockMatcher {
    public BlockMatcherWithPropertyNotStrict(Block block, PropertyMap<?> properties) {
        this.block = block;
        this.properties = properties;
    }

    public static class PropertyMap<T extends Comparable<T>> extends HashMap<Property<T>,T> {}
    private final Block block;
    private final PropertyMap<?> properties;

    @Override
    public boolean opentc4$match(@Nullable Level atLevel, @NotNull BlockState state, @NotNull BlockPos pos) {
        if (state.getBlock() != block) {
            return false;
        }
        var propertiesInState = state.getProperties();

        for (var property : propertiesInState){
            if (!state.hasProperty(property)){
                return false;
            }
            var value = properties.get(property);
            if (value == null) {
                continue;
            }
            var matchingPropertyValue = state.getValue(property);
            if (!Objects.equals(matchingPropertyValue,value)){
                return false;
            }
        }
        return true;
    }
}
