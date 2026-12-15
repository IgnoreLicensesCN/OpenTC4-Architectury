package com.linearity.opentc4.mixin.client.render;

import com.linearity.opentc4.client.MultiBakedQuad;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.ArrayList;
import java.util.List;

@Mixin(SimpleBakedModel.class)
public class SimpleBakedModelMixin {
    @WrapMethod(
            method = "getQuads"
    )
    private List<BakedQuad> opentc4$getMultiQuads(
            @Nullable BlockState blockState,
            @Nullable Direction direction,
            RandomSource randomSource,
            Operation<List<BakedQuad>> original){
        if (direction != null) {
            for (int _ignored = 0;_ignored < direction.ordinal();++_ignored){
                randomSource.nextBoolean();
            }
        }
        return opentc4$generateResultForQuads(original.call(blockState, direction, randomSource),randomSource);
    }

    @Unique
    private static List<BakedQuad> opentc4$generateResultForQuads(List<BakedQuad> faces, RandomSource randomSource){
        if (faces.stream().anyMatch(quad -> quad instanceof MultiBakedQuad)){
            List<BakedQuad> result = new ArrayList<>(faces.size());
            for (var f:faces){
                if (f instanceof MultiBakedQuad multi){
                    result.add(multi.quads.get(randomSource.nextInt(multi.quads.size())));
                }else {
                    randomSource.nextBoolean();
                    result.add(f);
                }
            }
            return result;
        }
        return faces;
    }
}
