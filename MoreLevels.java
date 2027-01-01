import java.util.ArrayList;

/**
 * Levels 4 and 5: Server Room and Rooftop Exit.
 * In an answer, "a|b" means either a or b is accepted.
 */
public class MoreLevels {

    public static void addTo(ArrayList<Room> rooms) {
        // The digits are starting values; randomizeCode() changes them each game.

        // Level 4: 3 attempts per puzzle
        Room server = new Room("Server Room",
                "Blinking racks and humming fans. A keypad guards the stairwell.", 4, 3);
        server.addPuzzle(new CodeLockPuzzle(
                "Java: which keyword does a class use to adopt an interface?",
                "implements", "A class does this to an interface; it does not extend it.", 2, 3));
        server.addPuzzle(new CodeLockPuzzle(
                "Java: Parent p = new Child(); p.show(); show() is overridden. "
                        + "Whose version runs: parent or child?",
                "child|child class", "Think runtime polymorphism: the object decides.", 7, 3));
        server.addPuzzle(new CodeLockPuzzle(
                "Java: which block runs whether or not an exception is caught?",
                "finally|finally block", "It comes after try and catch.", 5, 3));
        rooms.add(server);

        // Level 5: 2 attempts per puzzle
        Room rooftop = new Room("Rooftop Exit",
                "Cold wind and city lights. The last door stands between you and freedom.", 5, 2);
        rooftop.addPuzzle(new NumberPuzzle(
                "Java: an ArrayList has 3 items. You add 2 and remove 1. What does size() return?",
                4, "size() counts what is in the list right now.", 8, 2));
        rooftop.addPuzzle(new CodeLockPuzzle(
                "Java: which class is wrapped around FileReader to read a file line by line?",
                "BufferedReader", "It keeps a buffer and has readLine().", 1, 2));
        rooftop.addPuzzle(new CodeLockPuzzle(
                "Java: which checked exception does new FileReader() throw if the file is missing?",
                "FileNotFoundException", "Its name says the file was not found.", 6, 2));
        rooms.add(rooftop);
    }
}