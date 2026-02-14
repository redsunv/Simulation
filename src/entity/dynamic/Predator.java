package entity.dynamic;

import coordinates.Coordinates;
import coordinates.CoordinatesShift;
import entity.Creature;
import entity.Entity;
import game.GameMap;

import java.util.*;

/// хищник
public class Predator extends Creature {
    private GameMap map;

    public Predator(Coordinates coordinates, int SPEED, int MAX_HP, int ATTACK_POWER) {
        super(coordinates, SPEED, MAX_HP, ATTACK_POWER);

    }

    @Override
    public boolean isFood(Entity entity) {
        return entity instanceof Herbivore;
    }

    @Override
    public void attack(GameMap map, Coordinates goal, int ATTACK_POWER) {
        Coordinates current = this.getCoordinates();
        if (current == null) return;

        Entity target = map.getEntity(goal);


        if (target instanceof Herbivore herbivore) {
            herbivore.reduceHP(ATTACK_POWER);


            if (herbivore.isCreatureDead(map)) {
                map.removeDeadCreature(herbivore);
                this.increaseHP(5);
                hangerCounter();

            }
        }
    }
    public void checkHunger(int turn) {
        turnsWithoutFood++;
        if (turnsWithoutFood >= MAX_TURNS_WITHOUT_FOOD) {
            reduceHP(5);
            turnsWithoutFood = 0;
        }
    }

    public void hangerCounter() {
        turnsWithoutFood = 0;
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
        return "\uD83E\uDD88";
    }

    @Override
    public boolean isObstacle(Creature creature, Coordinates coordinates) {
        return creature instanceof Predator;
    }


}

