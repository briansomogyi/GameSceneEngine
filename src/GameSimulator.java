import game.*;
import game.Character;
import game.CharacterBuilder; // <-- ADDED THIS IMPORT
import game.engine.GameEngine;
import game.engine.InvalidMoveException;
import game.factories.*;

import java.util.List;

public class GameSimulator {
    public static void main(String[] args) {

        List<String> sceneTypesToTest = List.of("European", "Asian", "African");

        System.out.println("--- STARTING BATCH SIMULATION (Testing all scene types) ---");
        System.out.println();

        for (String sceneType : sceneTypesToTest) {
            System.out.println("**************************************************");
            System.out.println("           RUNNING SIMULATION FOR: " + sceneType);
            System.out.println("**************************************************");

            int boardWidth = 100;
            int boardLength = 100;
            int numHouses = 5;

            GameEngine.initialize(boardWidth, boardLength);
            GameEngine engine = GameEngine.getInstance();

            ISceneFactory sceneFactory = switch (sceneType) {
                case "Asian" -> new AsianSceneFactory();
                case "African" -> new AfricanSceneFactory();
                default -> new EuropeanSceneFactory();
            };

            System.out.println("--- Building Scene: " + sceneType + " ---");
            for (int i = 0; i < numHouses; i++) {
                Position housePos = new Position(10 + (i * 15), 10 + (i * 10));
                Size houseSize = new Size(10, 10);
                Building house = sceneFactory.createHouse(housePos, houseSize);
                engine.addObject(house);
            }

            Character human1 = new CharacterBuilder() // <-- CHANGED
                    .description("Human 1").age(30).ability("Swordsman").build();

            Character human2 = new CharacterBuilder() // <-- CHANGED
                    .description("Human 2").position(2, 2).age(25).ability("Archer").build();

            Character elf1 = new CharacterBuilder() // <-- CHANGED
                    .description("Elf 1").position(5, 5).age(150).size(1, 1).ability("Magic").build();

            Group legion = new GroupBuilder().description("First Legion").position(0, 0).addMember(human1).addMember(human2).build();

            engine.addObject(legion); // Adds members (human1, human2)
            engine.addObject(elf1);   // Adds elf1

            engine.render();

            System.out.println("--- Executing Moves ---");

            try {
                System.out.println("--- Attempting valid move (Human 1)... ---");
                engine.moveObject(human1, 5, 50);
                System.out.println("Move SUCCEEDED.");
            } catch (InvalidMoveException e) {
                System.out.println("Move FAILED: " + e.getMessage());
            } finally {
                // This block is guaranteed to run,
                // showing the state after the attempt.
                engine.render();
            }

            try {
                // This move will fail, as it collides with "House 1" at (25, 20)
                System.out.println("--- Attempting invalid move (Human 2 on House 1)... ---");
                engine.moveObject(human2, 26, 21); // House 1 is at (25,20) with size (10,10)
                System.out.println("Move SUCCEEDED."); // This line will not be reached
            } catch (InvalidMoveException e) {
                System.out.println("Move FAILED: " + e.getMessage());
            } finally {
                engine.render();
            }

            try {
                // This move will succeed
                System.out.println("--- Attempting valid move (Human 2 next to House 1)... ---");
                engine.moveObject(human2, 14, 21);
                System.out.println("Move SUCCEEDED.");
            } catch (InvalidMoveException e) {
                System.out.println("Move FAILED: " + e.getMessage());
            } finally {
                engine.render();
            }

            try {
                // Move the group. Both members (Human 1, Human 2) will move
                System.out.println("--- Moving the Legion ---");
                engine.moveObject(legion, 40, 40); // This moves the group's reference point
                // and applies the delta to all members.
                System.out.println("Move SUCCEEDED.");
            } catch (InvalidMoveException e) {
                System.out.println("Move FAILED: " + e.getMessage());
            } finally {
                engine.render();
            }

            try {
                // This group move will fail, as Elf 1 (not in group) is at (5,5)
                // and Human 1 (in group) would collide with House 0 at (10, 10).
                System.out.println("--- Attempting invalid group move ---");
                engine.moveObject(legion, 8, 8);
                System.out.println("Move SUCCEEDED."); // This line will not be reached
            } catch (InvalidMoveException e) {
                System.out.println("Move FAILED: " + e.getMessage());
            } finally {
                engine.render();
            }

            // CRITICAL: We shut down the Singleton instance
            // so it can be re-initialized in the next loop.
            GameEngine.shutdown();

            System.out.println();
        }

        System.out.println("**************************************************");
        System.out.println("--- BATCH SIMULATION COMPLETE ---");
        System.out.println("**************************************************");
    }
}