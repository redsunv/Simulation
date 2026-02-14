package entity.staric;

import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import entity.Creature;
import entity.Entity;
import entity.dynamic.Herbivore;
import entity.dynamic.Predator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Seaweed extends Entity {

    public Seaweed(Coordinates coordinates) {
        super(coordinates);

    }

    @Override
    protected Set<CoordinatesShift> getEntitiesMoves() {
        return new HashSet<>();
    }

    @Override
    public String getSprite() {
        return "\uD83E\uDD6C";
    }

    @Override
    public boolean isObstacle(Creature creature, Coordinates coordinates) {
        if (creature instanceof Herbivore){
            return false;
        }
        return true;
    }


}
