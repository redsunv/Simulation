import game.*;

public class Main {
    public static void main(String[] args) {
        GameMap map = new GameMap();
        MapConsoleRender mapConsoleRender = new MapConsoleRender();
        EnteringParametersImpl startGame = new EnteringParametersImpl();


        startGame.enterParametersForMap(map);

        map.setupEntityPositions();

        Simulation simulation = new Simulation(map, mapConsoleRender);

        simulation.choiceParameters();
    }
}