package entity.dynamic;

import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import entity.Creature;
import entity.Entity;
import entity.staric.Seaweed;
import game.BFS;
import game.GameMap;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Herbivore extends Creature {

    public Herbivore(Coordinates coordinates, int SPEED, int MAX_HP, int ATTACK_POWER) {
        super(coordinates, SPEED, MAX_HP, ATTACK_POWER);
    }

    @Override
    public boolean isFood(Entity entity) {
        return entity instanceof Seaweed;
    }

    @Override
    public void attack(GameMap map,Coordinates goal, int ATTACK_POWER) {
        Coordinates current = this.getCoordinates();
        if (current == null) return;

        Entity target = map.getEntity(goal);


        if (target instanceof Seaweed) {
            map.removeEntities(current);
            map.addEntity(goal,this);
            this.setCoordinates(goal);
            this.increaseHP(5);

        }
    }

    @Override
    public void increaseHP(int amount) {
        currentHP += amount;

    }

    @Override
    protected Set<CoordinatesShift> getEntitiesMoves() {
        return new HashSet<>(Arrays.asList(
                new CoordinatesShift(1, 0),  // вправо
                new CoordinatesShift(-1, 0), // влево

                new CoordinatesShift(0, 1),   // вниз
                new CoordinatesShift(0, -1),  // вверх

                new CoordinatesShift(1, 1),   // вправо-вниз (диагональ)
                new CoordinatesShift(1, -1),  // вправо-вверх (диагональ)

                new CoordinatesShift(-1, 1),  // влево-вниз (диагональ)
                new CoordinatesShift(-1, -1)   // влево-вверх (диагональ)
        ));
    }

    @Override
    public String getSprite() {
        return "\uD83E\uDDDC";
    }

    @Override
    public boolean isObstacle(Creature creature, Coordinates coordinates) {
        if (creature instanceof Herbivore){
            return false;
        }
        return true;
    }




    }



