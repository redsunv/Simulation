package game;

import entity.Creature;
import entity.dynamic.Predator;

import java.util.List;
import java.util.Scanner;

public class Simulation {
    private  GameMap gameMap;
    private  BFS bfs;
    private  MapConsoleRender renderer;
    private int turnCount = 0;

    Scanner scanner = new Scanner(System.in);


    public Simulation(GameMap gameMap, MapConsoleRender renderer) {
        this.gameMap = gameMap;
        this.bfs = new BFS(gameMap);
        this.renderer = renderer;
    }

    public void choiceParameters() {
        System.out.println(" MODE SELECT");
        System.out.println("1 - Automatic mode (non-stop)");
        System.out.println("2 - Turn-based mode (ENTER - next move)");
        System.out.print("Input: ");

        String input = scanner.nextLine().toLowerCase();

        if (input.equals("1")) {
            runAutoModeSimulation();
        } else if (input.equals("2")) {
            runStepByStepMode(scanner);
        } else {
            System.out.println("Incorrect input. Please try again.");
            choiceParameters();
        }

        scanner.close();
    }

    private void runStepByStepMode(Scanner scanner) {
        System.out.println("TURN-BASED MODE");
        renderer.render(gameMap);
        System.out.println(gameMap.getCreatureStats(gameMap));

        while (!bfs.isGameOver()) {
            System.out.print("Press ENTER for next move (or 'q' to quit): ");
            String choice = scanner.nextLine().toLowerCase();

            if (choice.equals("q")) {
                System.out.println("Thanks for playing! Goodbye!");
                break;
            } else if (choice.isEmpty()) {
                turnCount++;
                System.out.println(" " + turnCount + " MOVE");
                makeOneTurn();
                renderer.render(gameMap);
                System.out.println(gameMap.getCreatureStats(gameMap));
            } else {
                System.out.println("Incorrect input. Please try again.");
            }
        }
        gameOver();
    }

    private void makeOneTurn() {
        List<Creature> creatures = gameMap.getAllCreatures();

        for (Creature creature : creatures) {
            if (!creature.isCreatureDead(gameMap) &&
                    gameMap.getCoordinatesOfEntity(creature) != null) {
                bfs.makeMove(creature);
            }
        }

        for (Creature creature : gameMap.getAllCreatures()) {
            if (creature instanceof Predator predator) {
                predator.checkHunger(turnCount);
            }
        }

        for (Creature creature : gameMap.getAllCreatures()) {
            if (creature.isCreatureDead(gameMap)) {
                gameMap.removeDeadCreature(creature);
            }
        }
    }

    public void runAutoModeSimulation() {
        System.out.println("AUTOMATIC MODE");
        renderer.render(gameMap);
        System.out.println(gameMap.getCreatureStats(gameMap));

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        while (!bfs.isGameOver()) {
            turnCount++;
            System.out.println(" " + turnCount + " MOVE");
            makeOneTurn();
            renderer.render(gameMap);
            System.out.println(gameMap.getCreatureStats(gameMap));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        gameOver();
    }

    public void gameOver() {
        System.out.println("GAME OVER");
        System.out.println("All moves: " + turnCount);
        gameMap.getWinner(gameMap);

        startAgain();
    }

    public void startAgain(){
        System.out.println( );
        System.out.println("PLAY AGAIN?");
        System.out.println("'s' - start again");
        System.out.println("'q' - quit the game");
        String choices = scanner.nextLine().toLowerCase();

        if (choices.equals("s")) {
            createNewGame();
        } else if (choices.equals("q")) {
                System.out.println("Thanks for playing! Goodbye!");
                scanner.close();
                System.exit(0);
        } else {
            System.out.println("Incorrect input. Please try again.");
            startAgain();
        }

        scanner.close();
    }

    public void createNewGame(){
        GameMap newGameMap = new GameMap();
        EnteringParametersImpl enteringParameters = new EnteringParametersImpl();

        System.out.println("CREATE NEW GAME");
        enteringParameters.enterParametersForMap(newGameMap);

        newGameMap.setupEntityPositions();
        this.gameMap = newGameMap;
        this.bfs = new BFS(newGameMap);
        this.turnCount = 0;

        choiceParameters();
    }
    }
