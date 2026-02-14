package game;

import java.util.Scanner;

public class EnteringParametersImpl {


    public void enterParametersForMap(GameMap map) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to The Hunger Games!  \n" +
                "Before starting the game, choose the map parameters");
        map.setWidth(getDimension(scanner, "width"));
        map.setLength(getDimension(scanner, "length"));
    }


    private int getDimension(Scanner scanner, String dimensionName){
        int dimension;

        while (true) {
            System.out.printf("Enter %s map (integer from 5 to 15): ",
                    dimensionName);
            try {
                dimension = Integer.parseInt(scanner.nextLine());
                if (dimension < 5 || dimension > 15) {
                    System.out.printf("%s must be between 5 and 15. " +
                            "Try again.%n", dimensionName);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Incorrect input. Please try again.");
        }
    } return dimension;
}
}