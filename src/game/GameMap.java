package game;


import coordinates.Coordinates;
import entity.Creature;
import entity.Entity;
import entity.dynamic.Herbivore;
import entity.dynamic.Predator;
import entity.staric.Sea;
import entity.staric.Seashell;
import entity.staric.Seaweed;

import java.util.*;


public class GameMap {
    private int width;
    private int length;
    HashMap<Coordinates, Entity> entities = new HashMap<>();
    private final List<Entity> entityList = new ArrayList<>();


    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int mapSize() {
        return width * length;
    }

    public void setEntities(Coordinates coordinates, Entity entity) {
        entity.setCoordinates(coordinates);
        entities.put(coordinates, entity);
        entityList.add(entity);
    }

    public List<Creature> getAllCreatures() {
        List<Creature> creatures = new ArrayList<>();
        for (Entity entity : entityList) {
            if (entity instanceof Creature) {
                creatures.add((Creature) entity);
            }
        }
        return creatures;
    }
    public void removeDeadCreature(Creature creature) {
        Coordinates coordinates = getCoordinatesOfEntity(creature);
        if (coordinates != null) {
            removeEntities(coordinates);
        }
        entityList.remove(creature);
    }

    public Coordinates getCoordinatesOfEntity(Entity entity) {
        for (HashMap.Entry<Coordinates, Entity> entry : entities.entrySet()) {
            if (entry.getValue().equals(entity)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void removeEntities(Coordinates coordinates) {
        entities.remove(coordinates);
    }

    public void moveEntities(Coordinates from, Coordinates to) {
        Entity entity = getEntity(from);

        if (entity == null) {
            return;
        }

        if (from.equals(to)) {
            return;
        }
        if (!isCoordinateValid(to)) {
            return;
        }
        removeEntities(from);
        addEntity(to, entity);
        entity.setCoordinates(to);
    }

    public void setupEntityPositions() {

        entities.clear();
        entityList.clear();

        List<Entity> entitiesToPlace = new ArrayList<>();

        for (int i = 0; i < mapSize() * 0.04; i++) {
            entitiesToPlace.add(new Herbivore(new Coordinates(0, 0), 1, 50, 10));
        }
        for (int i = 0; i < mapSize() * 0.04; i++) {
            entitiesToPlace.add(new Predator(new Coordinates(0, 0), 1, 50, 10));
        }
        for (int i = 0; i < mapSize() * 0.06; i++) {
            entitiesToPlace.add(new Sea(new Coordinates(0, 0)));
        }
        for (int i = 0; i < mapSize() * 0.05; i++) {
            entitiesToPlace.add(new Seashell(new Coordinates(0, 0)));
        }
        for (int i = 0; i < mapSize() * 0.2; i++) {
            entitiesToPlace.add(new Seaweed(new Coordinates(0, 0)));
        }
        placeRandomEntities(entitiesToPlace);
    }


    public void placeRandomEntities(List<Entity> entitiesToPlace) {
        Random random = new Random();
        for (Entity entity : entitiesToPlace) {
            Coordinates randomCoordinates;
            do {
                int x = random.nextInt(getWidth());
                int y = random.nextInt(getLength());
                randomCoordinates = new Coordinates(x, y);
            } while (entities.containsKey(randomCoordinates));
            setEntities(randomCoordinates, entity);
        }
    }


    public Entity getEntity(Coordinates coordinates) {
        return entities.get(coordinates);
    }

    public boolean isCoordinatesEmpty(Coordinates coordinates) {
        return !entities.containsKey(coordinates);
    }


    public void addEntity(Coordinates to, Entity entity) {
        entities.put(to, entity);
        entity.setCoordinates(to);
        if (!entityList.contains(entity)) {
            entityList.add(entity);
        }
    }

    public boolean isCoordinateValid(Coordinates coordinates) {
        if (coordinates == null) {
            return false;
        }
        return coordinates.getX() >= 0 && coordinates.getX() < width &&
                coordinates.getY() >= 0 && coordinates.getY() < length;
    }


    public Map<String, Integer> getCreatureStats(GameMap map) {
        Map<String, Integer> stats = new HashMap<>();
        int herbivores = 0;
        int predators = 0;

       List<Creature> listOfCreature =  map.getAllCreatures();
        for (Creature creature: listOfCreature){
            if (creature instanceof Herbivore) {
                herbivores++;
            } else if (creature instanceof Predator) {
                predators++;
            }
        }

        stats.put("Herbivore", herbivores);
        stats.put("Predator", predators);


        return stats;
    }

    public void getWinner(GameMap map){
        Map<String, Integer> stats = getCreatureStats(map);
        int herbivores = stats.get("Herbivore");
        int predators = stats.get("Predator");
        if (herbivores > predators) {
            System.out.println("Herbivore is a winner!");
        } else if (predators > herbivores) {
            System.out.println("Predator is a winner!");
        } else {
            System.out.println("It's a tie!");
        }
    }
    }













