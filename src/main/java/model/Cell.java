package model;

import java.util.Objects;

public record Cell(Coordinate position, CellType type) {

    public Cell {
        Objects.requireNonNull(position,"position");
        Objects.requireNonNull(type,"type");
    }

    public boolean isTraversable() {
        return type.isTraversable();
    }

    public boolean isObstacle() {
        return type == CellType.OBSTACLE;
    }
}
