package entity.staric;

import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import entity.Creature;
import entity.Entity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Sea extends Entity {
    public Sea(Coordinates coordinates) {
        super(coordinates);
    }

    @Override
    protected Set<CoordinatesShift> getEntitiesMoves() {
        return new HashSet<>();// не двигается
    }

    @Override
    public String getSprite() {
        return "\uD83C\uDF0A";
    }

    @Override
    public boolean isObstacle(Creature creature, Coordinates coordinates) {
        return true;
    }



    }
