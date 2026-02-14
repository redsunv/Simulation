package game;

import coordinates.Coordinates;
import entity.Creature;
import entity.Entity;

import java.util.List;

public class MapConsoleRender {

    public void render(GameMap map) {
        System.out.print("HP: ");
        List<Creature> creatures = map.getAllCreatures();
        for (Creature creature : creatures) {
            System.out.print(getEntitySprite(creature) + ":" + creature.getCurrentHP() + " ");
        }
        System.out.println( );
        for (int y = 0; y < map.getLength(); y++) {
            StringBuilder line = new StringBuilder();
            for (int x = 0; x < map.getWidth(); x++) {
                Coordinates coordinates = new Coordinates(x, y);
                if (map.isCoordinatesEmpty(coordinates)) {
                    line.append(getSpriteForEmptySquare(coordinates));
                } else {
                    Entity entity = map.getEntity(coordinates);
                    line.append(getEntitySprite(entity));
                }

            }
            System.out.println(line);
        }

    }

    private String getSpriteForEmptySquare(Coordinates coordinates) {
        return "⬛";
    }

    public String getEntitySprite(Entity entity) {
        return entity.getSprite();
    }
}
