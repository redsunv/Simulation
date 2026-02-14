package entity.staric;

import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import entity.Creature;
import entity.Entity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Seashell extends Entity {

    public Seashell(Coordinates coordinates) {
        super(coordinates);

    }

    @Override
    protected Set<CoordinatesShift> getEntitiesMoves() {
        return new HashSet<>();
    }

    @Override
    public String getSprite() {
        return "\uD83D\uDC1A";
    }

    @Override
    public boolean isObstacle(Creature creature, Coordinates coordinates) {
        return true;
    }


    }


