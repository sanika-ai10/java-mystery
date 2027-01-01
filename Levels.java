import java.util.ArrayList;

/**
 * All rooms are set up here, so the terminal game and the web game
 * use exactly the same rooms. The puzzles for levels 1-3 are in QuestionBank.
 */
public class Levels {

    public static ArrayList<Room> build() {
        ArrayList<Room> rooms = new ArrayList<>();

        // Level 1: 5 attempts per puzzle -> code 317
        Room study = new Room("Study Room", "Dusty books and a flickering desk lamp. A locked oak door waits.", 1, 5);
        QuestionBank.fill(study, 1, 5, new int[] {3, 1, 7});
        rooms.add(study);

        // Level 2: 4 attempts per puzzle -> code 528
        Room library = new Room("Old Library", "Towering shelves and the smell of ancient paper.", 2, 4);
        QuestionBank.fill(library, 2, 4, new int[] {5, 2, 8});
        rooms.add(library);

        // Level 3: 3 attempts per puzzle -> code 946
        Room vault = new Room("Secret Vault", "A cold steel chamber. One final door glows red.", 3, 3);
        QuestionBank.fill(vault, 3, 3, new int[] {9, 4, 6});
        rooms.add(vault);

        // Person 3: add your one line for levels 4 and 5 here.

        return rooms;
    }
}
