package com.linearity.opentc4;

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

public enum ComplexHorizontalDirection implements StringRepresentable {
    NORTH_WEST("north_west", new Direction[]{Direction.NORTH, Direction.WEST}),
    NORTH_EAST("north_east", new Direction[]{Direction.NORTH, Direction.EAST}),
    SOUTH_EAST("south_east", new Direction[]{Direction.SOUTH, Direction.EAST}),
    SOUTH_WEST("south_west", new Direction[]{Direction.SOUTH, Direction.WEST}),
    ;
    public static final EnumProperty<ComplexHorizontalDirection> FACING = EnumProperty.create("facing", ComplexHorizontalDirection.class);
    private final Direction[] directions;
//    public final Direction mainDirecton;
    public final Vec3i offset;
    public final String name;


    ComplexHorizontalDirection(String name, Direction[] directions) {
        this.name = name;
        this.directions = directions;
//        this.mainDirecton = mainDirecton;
        Arrays.sort(this.directions, Comparator.comparingInt(Direction::ordinal));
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
            var mirroredA = mirror.mirror(directions[0]);
            var mirroredB = mirror.mirror(directions[1]);
            var arr = new Direction[]{mirroredA, mirroredB};
            result = findComplexDirectionForDirections(arr);
            if (result == null) {
                throw new IllegalStateException("cannot mirror directions:" + Arrays.toString(directions) + " for " + mirror);
            }

            mirrorResult.put(mirror, result);
        }
        return result;
    }

    public ComplexHorizontalDirection rotate(Rotation rotation) {
        var result = rotateResult.get(rotation);
        if (result == null) {
            var rotatedA = rotation.rotate(directions[0]);
            var rotatedB = rotation.rotate(directions[1]);
            var arr = new Direction[]{rotatedA, rotatedB};
            result = findComplexDirectionForDirections(arr);

            rotateResult.put(rotation, result);
        }
        return result;
    }

    public ComplexHorizontalDirection getOpposite() {
        var result = opposite.get(this);
        if (result == null) {
            var rotatedA = directions[0].getOpposite();
            var rotatedB = directions[1].getOpposite();
            var arr = new Direction[]{rotatedA, rotatedB};
            result = findComplexDirectionForDirections(arr);

            opposite.put(this, result);
        }
        return result;
    }

    public static ComplexHorizontalDirection findComplexDirectionForDirections(Direction[] arr/*would be sorted*/) {
        Arrays.sort(arr, Comparator.comparingInt(Direction::ordinal));
        for (var complexDirection : ComplexHorizontalDirection.values()) {
            if (Arrays.equals(complexDirection.directions, arr)) {
                return complexDirection;
            }
        }
        return null;
    }
}
