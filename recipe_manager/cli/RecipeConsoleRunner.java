package com.davidwerfelmann.recipe_manager.cli;

import com.davidwerfelmann.recipe_manager.domain.Recipe;
import com.davidwerfelmann.recipe_manager.repository.InMemoryRecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class RecipeConsoleRunner implements CommandLineRunner {

    private final InMemoryRecipeRepository repository;

    public RecipeConsoleRunner(InMemoryRecipeRepository repository) {
        this.repository = repository;
    }

    private void printHelp() {
        System.out.println();
        System.out.println("Type one of the following commands:");
        System.out.println("help - to display a list of commands");
        System.out.println("recipe list - to list available recipes");
        System.out.println("recipe show <id> - to show the details of a specific recipe");
        System.out.println("exit - to exit the program");
        System.out.println();
    }

    private void printRecipeHelp() {
        System.out.println();
        System.out.println("Recipe help text TBD.");
        System.out.println();
    }

    private void printRecipeList() {
        System.out.println();
        for (Recipe r : repository.findAll()) {
            System.out.println(r.toString());
        }
        System.out.println();
    }

    private void printRecipeById(int id) {
        System.out.println();
        Optional<Recipe> r = repository.findRecipeById(id);

        if (r.isPresent()) {
            System.out.println(r.get());
        } else {
            System.out.println("Recipe with id " + id + " not found. Type recipe list to view all recipes.");
        }
        System.out.println();
    }

    private void unknownCommand(String command) {
        System.out.println();
        System.out.println("You entered: " + command);
        System.out.println("'" + command + "' " + "is an unknown command. Type 'help' for a list of commands.");
    }

    @Override
    public void run(String... args) {
        repository.saveRecipe(new Recipe("Spaghetti Aglio e Olio"));
        repository.saveRecipe(new Recipe("Tofu Stir Fry"));

        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("Running Recipe Manager");

        while(true) {
            //Prompt the user
            System.out.println("Please enter a command:");
            System.out.print(">");

            //Await a response
            String raw = scanner.nextLine();
            String command = raw.trim().toLowerCase();

            if (command.equals("exit")) {
                break;
            }

            if (command.equals("help") || command.isEmpty()) {
                printHelp();
                continue;
            }

            String[] tokens = command.split("\\s+");

            if (tokens[0].equals("recipe")) {

                if (tokens.length == 1) {
                    printRecipeHelp();
                    continue;
                }

                if (tokens.length == 2 && tokens[1].equals("list")) {
                    printRecipeList();
                    continue;
                }

                if (tokens.length == 3 && tokens[1].equals("show")) {
                    try {
                        printRecipeById(Integer.parseInt(tokens[2]));
                    } catch (NumberFormatException e) {
                        System.out.println();
                        System.out.println("You entered " + "'" + raw + "'");
                        System.out.println("IDs must be a valid integer.");
                        System.out.println();
                        continue;
                    }

                    continue;
                }
                unknownCommand(raw);
                continue;
            }
            unknownCommand(raw);
        }
        //close the resource
        scanner.close();
    }
}