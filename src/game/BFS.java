package game;

import coordinates.Coordinates;
import entity.Creature;
import entity.Entity;
import entity.dynamic.Herbivore;
import entity.staric.Seaweed;

import java.util.*;

public class BFS {
    private final GameMap gameMap;


    public BFS(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public Coordinates findClosestPath(Creature creature,
                                       Coordinates startCoordinates) {

        if (creature == null || startCoordinates == null) {
            return null;
        }
        if (isTargetCoordinates(startCoordinates, creature)) {
            return startCoordinates;
        }
        Queue<Coordinates> queue = new LinkedList<>();
        Set<Coordinates> visited = new HashSet<>();
        Map<Coordinates, Coordinates> parentMap = new HashMap<>();

        queue.add(startCoordinates);
        visited.add(startCoordinates);
        parentMap.put(startCoordinates, null);

        while (!queue.isEmpty()) {
            Coordinates currentCoordinates = queue.poll();
            if (isTargetCoordinates(currentCoordinates, creature)) {

                return reconstructPath(parentMap, startCoordinates, currentCoordinates);


            }
            for (Coordinates neighbor : getNeighbours(currentCoordinates)) {
                if (gameMap.isCoordinateValid(neighbor)
                        && !visited.contains(neighbor)
                        && (isTargetCoordinates(neighbor, creature)
                        || isCellPassable(creature, neighbor))) {

                    queue.add(neighbor);
                    visited.add(neighbor);
                    parentMap.put(neighbor, currentCoordinates);
                }

            }
        }
        return startCoordinates;
    }

    private Coordinates reconstructPath(Map<Coordinates, Coordinates> parentMap,
                                        Coordinates startCoordinates,
                                        Coordinates currentCoordinates) {
        List<Coordinates> path = new LinkedList<>();
        Coordinates goal = currentCoordinates;

        while (goal != null) {
            path.add(goal);
            goal = parentMap.get(goal);
        }

        Collections.reverse(path);

        if (path.size() > 1) {
            return path.get(1); // второй элемент - первый шаг от старта
        }

        return startCoordinates;
    }


    private boolean isTargetCoordinates(Coordinates coordinates, Creature creature) {
        Entity entity = gameMap.getEntity((coordinates));
        return entity != null && creature.isFood(entity);


    }

    private boolean isCellPassable(Creature creature, Coordinates coordinates) {
        Entity entity = gameMap.getEntity(coordinates);
        if (entity == null) return true;
        if (isTargetCoordinates(coordinates, creature)) return true;
        return !entity.isObstacle(creature, coordinates);
    }

    private List<Coordinates> getNeighbours(Coordinates coordinates) {
        List<Coordinates> neighborsCoordinate = new ArrayList<>();
        int x = coordinates.getX();
        int y = coordinates.getY();
        neighborsCoordinate.add(new Coordinates(x, y - 1));
        neighborsCoordinate.add(new Coordinates(x + 1, y));
        neighborsCoordinate.add(new Coordinates(x, y + 1));
        neighborsCoordinate.add(new Coordinates(x - 1, y));


        return neighborsCoordinate;
    }

    public void makeMove(Creature creature) {
        Coordinates current = creature.getCoordinates();
        if (current == null)
            return;


        Coordinates nextStep = findClosestPath(creature, current);
        if (nextStep == null || nextStep.equals(current)) return;

        Entity nextStepEntity = gameMap.getEntity(nextStep);

        //если пустая келтка
        if (nextStepEntity == null) {
            gameMap.removeEntities(current);
            gameMap.addEntity(nextStep, creature);
            creature.setCoordinates(nextStep);
            return;
        }
        // на клетке еда
        if (creature.isFood(nextStepEntity)) {

            creature.attack(gameMap,nextStep, 10);

            Entity afterAttack = gameMap.getEntity(nextStep);
            if (afterAttack == null) {
                gameMap.removeEntities(current);
                gameMap.addEntity(nextStep, creature);
                creature.setCoordinates(nextStep);

            }
        }
    }
    public boolean isGameOver() {
        Map<String, Integer> stats = gameMap.getCreatureStats(gameMap);
        return stats.get("Herbivore") == 0 || stats.get("Predator") == 0;
    }


}

