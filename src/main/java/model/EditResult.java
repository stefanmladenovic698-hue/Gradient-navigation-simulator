package model;

public enum EditResult {
    APPLIED("Change applied."),
    UNCHANGED("Nothing to change."),
    OUT_OF_BOUNDS("That position is outside the grid."),
    OCCUPIED_BY_START("That cell is the start cell."),
    OCCUPIED_BY_DESTINATION("That cell is the destination cell."),
    BLOCKED_BY_OBSTACLE("That cell is an obstacle. Remove it first.");

    private final String description;

    EditResult(String description) {
        this.description = description;
    }

    public String description() {
        return description;
    }

    public boolean isApplied() {
        return this == APPLIED;
    }

    public boolean isRejected() {
        return this != APPLIED && this != UNCHANGED;
    }
}
