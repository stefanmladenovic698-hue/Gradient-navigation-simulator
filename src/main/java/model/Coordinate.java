package model;

public record Coordinate(int columnn,int row) {

    public Coordinate offset(int columnnDelta,int rowDelta){
        return new Coordinate(columnn + columnnDelta,row + rowDelta);
    }

    @Override
    public String toString() {
        return "(" + columnn + ", " + row + ")";
    }
}
