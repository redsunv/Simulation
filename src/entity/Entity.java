package entity;


import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import java.util.Set;

public abstract class Entity {
    public Coordinates coordinates;


    public Entity(Coordinates coordinates) {
        this.coordinates = coordinates;
    }



    protected abstract Set<CoordinatesShift> getEntitiesMoves();


    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public abstract String getSprite();


    public abstract boolean isObstacle(Creature creature, Coordinates coordinates);

}


