package entity;

import coordinates.Coordinates;
import game.GameMap;

import java.util.Map;

public abstract class Creature extends Entity {

    protected int SPEED = 1;
    protected int MAX_HP = 50;
    protected int currentHP = MAX_HP;
    protected int ATTACK_POWER = 10;
    protected int turnsWithoutFood = 0;
    protected final int MAX_TURNS_WITHOUT_FOOD = 3;

    private Coordinates coordinates;

    @Override
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Creature(Coordinates coordinates, int SPEED, int MAX_HP, int ATTACK_POWER) {
        super(coordinates);
        this.SPEED = SPEED;
        this.MAX_HP = MAX_HP;
        this.ATTACK_POWER = ATTACK_POWER;
    }


    public void checkHanger() {
        turnsWithoutFood++;
        if (turnsWithoutFood >= MAX_TURNS_WITHOUT_FOOD) {
            reduceHP(10);
            turnsWithoutFood =0;
        }
    }

    public void hangerCounter() {
        turnsWithoutFood = 0;
    }

    public void increaseHP(int amount) {
        currentHP += amount;
        if (currentHP > MAX_HP) {
            currentHP = MAX_HP;
        }

    }

    public void reduceHP(int damage) {
        currentHP -= damage;
        if (currentHP < 0) {
            currentHP = 0;
        }
    }

    public boolean isCreatureDead(GameMap map) {
        return currentHP == 0;
    }


    public int getCurrentHP() {
        return currentHP;
    }

    public abstract boolean isFood(Entity entity);

    public abstract void attack(GameMap map, Coordinates target, int ATTACK_POWER);

}



