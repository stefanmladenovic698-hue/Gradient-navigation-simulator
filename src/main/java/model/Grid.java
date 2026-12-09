package model;

import java.util.Objects;

public final class Grid {
    public static final int DEFAULT_COULMNNS = 25;
    public static final int DEFAULT_ROWS = 18;

    private final int columns;
    private final int rows;
    private final Cell[][] cells;

    public Grid(int columns, int rows) {
        if(columns < 1 || rows < 1){
            throw new IllegalArgumentException("Grid dimensions must be positive, got" + columns + "x" + rows);
        }
        this.columns = columns;
        this.rows = rows;
        this.cells = new Cell[rows][columns];
        for(int row  = 0;row < rows;row++){
            for(int column = 0;column < columns;column++){
                cells[row][column] = new Cell(new Coordinate(column,row),CellType.EMPTY);
            }
        }
    }

    public int getColumns() {
        return columns;
    }

    public int getRows() {
        return rows;
    }

    public boolean isInside(Coordinate coordinate){
        Objects.requireNonNull(coordinate,"coordinate");
        return coordinate.columnn() >= 0 && coordinate.columnn() <= columns && coordinate.row() >= 0 && coordinate.row() <= rows;
    }

    private void requireInside(Coordinate coordinate){
        if(!isInside(coordinate)){
            throw new IllegalArgumentException(coordinate + " is outside the " + columns + "x" + rows + " grid");
        }
    }

    public Cell cellAt(Coordinate coordinate){
        requireInside(coordinate);
        return cells[coordinate.row()][coordinate.columnn()];
    }

    public boolean isTraversable(Coordinate coordinate){
       return isInside(coordinate) && cellAt(coordinate).isTraversable();
    }

    public boolean isObstacle(Coordinate coordinate){
        return isInside(coordinate) && cellAt(coordinate).isObstacle();
    }

    public boolean setType(Coordinate coordinate,CellType type){
        requireInside(coordinate);
        Cell current = cells[coordinate.row()][coordinate.columnn()];
        if(current.type() == type){
            return false;
        }
        cells[coordinate.row()][coordinate.columnn()] = new Cell(coordinate,type);
        return true;
    }

    public boolean addObstacle(Coordinate coordinate){
        return setType(coordinate,CellType.OBSTACLE);
    }

    public boolean removeObstacle(Coordinate coordinate){
        return setType(coordinate,CellType.EMPTY);
    }

    public void clearObstacles(){
        for(int row = 0;row < rows;row++){
            for(int column = 0;column < columns;column++){
                cells[row][column] = new Cell(new Coordinate(column,row),CellType.EMPTY);
            }
        }
    }


}
