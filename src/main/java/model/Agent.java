package model;

import java.util.Objects;

public class Agent {

    private Coordinate position;

    public Agent(Coordinate initialPosition) {
        this.position = Objects.requireNonNull(initialPosition,"initialPosition");
    }

    public Coordinate getPosition() {
        return position;
    }

    void moveTo(Coordinate newPosition){
        this.position = Objects.requireNonNull(newPosition,"newPositions");
    }
}
