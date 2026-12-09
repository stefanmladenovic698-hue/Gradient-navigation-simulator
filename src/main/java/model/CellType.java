package model;

public enum CellType {
    EMPTY(true),
    OBSTACLE(false);


    private final boolean traversable;

    CellType(boolean traversable) {
        this.traversable = traversable;
    }

    public boolean isTraversable() {
        return traversable;
    }
}
