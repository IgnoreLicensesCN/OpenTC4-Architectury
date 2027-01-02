package com.linearity.opentc4.utils.directions;

import net.minecraft.core.Direction;

import java.util.*;
import java.util.stream.Collectors;

public class OrthogonalDirections {
    public static Map<Direction, Set<Direction>> ORTHOGONAL_DIRECTIONS =
            new EnumMap<>(Direction.class);
    public static Map<Direction, Set<Direction>> ORTHOGONAL_HORIZONTAL =
            new EnumMap<>(Direction.class);

    static {
        for (Direction direction : Direction.values()) {
            ORTHOGONAL_DIRECTIONS.computeIfAbsent(
                    direction,
                    dir -> Arrays
                            .stream(Direction.values())
                            .filter(d -> d.getAxis() != dir.getAxis())
                            .collect(Collectors.toSet())
            );
            ORTHOGONAL_HORIZONTAL.computeIfAbsent(
                    direction,
                    dir -> Arrays
                            .stream(Direction.values())
                            .filter(d -> d.getAxis() != dir.getAxis())
                            .filter(d -> d.getStepY() == 0)
                            .collect(Collectors.toSet())
            );
        }
    }

    public static Set<Direction> getOrthogonal(Direction direction) {
        return ORTHOGONAL_DIRECTIONS.get(direction);
    }
    public static Set<Direction> getOrthogonalHorizontal(Direction direction) {
        return ORTHOGONAL_HORIZONTAL.get(direction);
    }

}
