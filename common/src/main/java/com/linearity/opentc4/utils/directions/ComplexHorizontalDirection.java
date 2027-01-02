package com.linearity.opentc4.utils.directions;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;

@Getter
public enum ComplexHorizontalDirection implements StringRepresentable {
    NORTH_WEST("north_west", new Direction[]{Direction.NORTH, Direction.WEST}),
    NORTH_EAST("north_east", new Direction[]{Direction.NORTH, Direction.EAST}),
    SOUTH_EAST("south_east", new Direction[]{Direction.SOUTH, Direction.EAST}),
    SOUTH_WEST("south_west", new Direction[]{Direction.SOUTH, Direction.WEST}),
    ;
    public static final EnumProperty<ComplexHorizontalDirection> FACING = EnumProperty.create("facing", ComplexHorizontalDirection.class);
    private final List<Direction> directions;
//    public final Direction mainDirecton;
    public final Vec3i offset;
    public final String name;


    ComplexHorizontalDirection(String name, Direction[] directions) {
        this.name = name;
        Arrays.sort(directions, Comparator.comparingInt(Direction::ordinal));
        this.directions = ImmutableList.copyOf(directions);
//        this.mainDirecton = mainDirecton;
        ;
        this.offset = directions[0].getNormal().relative(directions[1]);
    }

    @Override
    public @NotNull String getSerializedName() {
        return name;
    }

    private final EnumMap<Mirror, ComplexHorizontalDirection> mirrorResult = new EnumMap<>(Mirror.class);
    private final EnumMap<Rotation, ComplexHorizontalDirection> rotateResult = new EnumMap<>(Rotation.class);
    private static final EnumMap<Direction, ComplexHorizontalDirection> mainDirectionMapping = new EnumMap<>(Direction.class);
    private static final EnumMap<ComplexHorizontalDirection, ComplexHorizontalDirection> opposite = new EnumMap<>(ComplexHorizontalDirection.class);

//    public static ComplexHorizontalDirection ofMainDirection(Direction mainDirection) {
//        return mainDirectionMapping.computeIfAbsent(mainDirection, dir -> switch (dir) {
//            case NORTH -> ComplexHorizontalDirection.NORTH_WEST;
//            case EAST -> ComplexHorizontalDirection.NORTH_EAST;
//            case SOUTH -> ComplexHorizontalDirection.SOUTH_EAST;
//            case WEST -> ComplexHorizontalDirection.SOUTH_WEST;
//            default -> throw new IllegalArgumentException("not impl yet for " + mainDirection);
//        });
//    }

    public ComplexHorizontalDirection mirror(Mirror mirror) {
        var result = mirrorResult.get(mirror);
        if (result == null) {
            var mirroredA = mirror.mirror(directions.get(0));
            var mirroredB = mirror.mirror(directions.get(1));
            result = findComplexDirectionForDirections(mirroredA, mirroredB);
            if (result == null) {
                throw new IllegalStateException("cannot mirror directions:" + mirroredA + " " + mirroredB + " for " + mirror);
            }

            mirrorResult.put(mirror, result);
        }
        return result;
    }

    public ComplexHorizontalDirection rotate(Rotation rotation) {
        var result = rotateResult.get(rotation);
        if (result == null) {
            var rotatedA = rotation.rotate(directions.get(0));
            var rotatedB = rotation.rotate(directions.get(1));
            result = findComplexDirectionForDirections(rotatedA, rotatedB);

            rotateResult.put(rotation, result);
        }
        return result;
    }

    public ComplexHorizontalDirection getOpposite() {
        var result = opposite.get(this);
        if (result == null) {
            var rotatedA = directions.get(0).getOpposite();
            var rotatedB = directions.get(1).getOpposite();
            result = findComplexDirectionForDirections(rotatedA, rotatedB);

            opposite.put(this, result);
        }
        return result;
    }

    public static ComplexHorizontalDirection findComplexDirectionForDirections(Direction dir0, Direction dir1) {
//        Arrays.sort(dirs, Comparator.comparingInt(Direction::ordinal));
        if (dir0.ordinal() > dir1.ordinal()) {
            var dirCache = dir0;
            dir0 = dir1;
            dir1 = dirCache;
        }
        for (var complexDirection : ComplexHorizontalDirection.values()) {
            if (complexDirection.directions.get(0) == dir0 &&  complexDirection.directions.get(1) == dir1) {
                return complexDirection;
            }
        }
        return null;
    }
}
