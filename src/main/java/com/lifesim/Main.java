package com.lifesim;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.lifesim.engine.GameEngine;
import com.lifesim.model.Choice;
import com.lifesim.model.LifeEvent;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameEngine gameEngine = new GameEngine();
        
        while (!gameEngine.isGameOver()) {
            System.out.println("\n" + gameEngine.getPlayer());
            System.out.println("1. Age up (+1 year)");
            System.out.println("2. Quit");
            System.out.print("Choose: ");

            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                gameEngine.ageUp();
                Optional<LifeEvent> eventOpt = gameEngine.pickEventForCurrentAge();
                
                if (eventOpt.isPresent()) {
                    LifeEvent event = eventOpt.get();
                    System.out.println(event.title());
                    System.out.println(event.description());
                
                    List<Choice> choices = event.choices();
                    for (int i = 0; i < choices.size(); i++) {
                        System.out.println((i + 1) + ". " + choices.get(i).text());
                    }

                    int choiceIndex = readChoiceIndex(scanner, choices.size());
                    Choice chosen = choices.get(choiceIndex);

                    gameEngine.applyChoice(chosen);
                    System.out.println("\n> " + chosen.outcomeText());
                }
            } else if (input.equals("2")) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
        if (gameEngine.isGameOver()) {
            System.out.println(gameEngine.getEndingSummary());
        }
        scanner.close();
    }

    private static int readChoiceIndex(Scanner scanner, int maxChoices) {
        while (true) {
            System.out.print("Choose an option: ");
            String input = scanner.nextLine().trim();
            try {
                int num = Integer.parseInt(input);
                if (num >= 1 && num <= maxChoices) {
                    return num - 1;
                }
            } catch (NumberFormatException ignored) {
                
            }
            System.out.println("Please enter a number between 1 and " + maxChoices + ".");
        }
    }
}
