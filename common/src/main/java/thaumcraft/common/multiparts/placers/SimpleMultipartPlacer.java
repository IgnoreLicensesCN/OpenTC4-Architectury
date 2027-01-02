package thaumcraft.common.multiparts.placers;

import com.linearity.opentc4.VecTransformations;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.multiparts.MultipartMatchInfo;

public record SimpleMultipartPlacer(IBlockPlacer[][][]/*[y][x][z]*/ multipartPlacer, BlockPos defaultBlockPosRelated) implements IMultipartPlacer {


    public void place(
            @NotNull Level level,
            @NotNull BlockPos transformBaseInWorld,
            @NotNull MultipartMatchInfo multipartMatchInfo
    ){
        place(level,defaultBlockPosRelated, transformBaseInWorld, multipartMatchInfo);
    }
    public void place(
            @NotNull Level level,
            @NotNull BlockPos transformBaseInMultipart,
            @NotNull BlockPos transformBaseInWorld,
            @NotNull MultipartMatchInfo multipartMatchInfo
    ) {
        //TODO:Fix transform error inside
        VecTransformations.Rotation3D rotation = multipartMatchInfo.usingRotation();
        VecTransformations.Mirror3D mirror = multipartMatchInfo.usingMirror();

        for (int y = 0; y < multipartPlacer.length; y++) {
            IBlockPlacer[][] atY = multipartPlacer[y];
            if (atY == null) continue;

            for (int x = 0; x < atY.length; x++) {
                IBlockPlacer[] atYX = atY[x];
                if (atYX == null) continue;

                for (int z = 0; z < atYX.length; z++) {
                    IBlockPlacer placer = atYX[z];
                    if (placer == null) continue;

                    BlockPos relatedPos = new BlockPos(x,y,z);

                    BlockPos worldPos = VecTransformations.transformRelatedPos(
                            relatedPos,
                                    transformBaseInMultipart,
                            rotation,
                            mirror
                    ).offset(transformBaseInMultipart.multiply(-1))
                            .offset(transformBaseInWorld);

                    placer.place(level, worldPos, multipartMatchInfo);
                }
            }
        }
    }
}
