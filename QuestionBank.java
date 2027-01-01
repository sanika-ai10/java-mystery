import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Question bank for levels 1-3: 9 puzzles per level.
 * Every call to fill() adds 3 different puzzles, chosen at random.
 * In an answer, "a|b|c" means any of a, b or c is accepted.
 */
public class QuestionBank {

    private static final int PUZZLES_PER_ROOM = 3;

    /** Builds a puzzle once we know its clue digit and attempts. */
    private interface Maker {
        Puzzle make(int digit, int attempts);
    }

    /** Adds 3 random puzzles to the room. digits[i] goes to the i-th puzzle. */
    public static void fill(Room room, int level, int attempts, int[] digits) {
        List<Maker> bank = new ArrayList<>(bankFor(level));
        Collections.shuffle(bank);
        for (int i = 0; i < PUZZLES_PER_ROOM; i++) {
            room.addPuzzle(bank.get(i).make(digits[i], attempts));
        }
    }

    private static List<Maker> bankFor(int level) {
        switch (level) {
            case 1:  return level1();
            case 2:  return level2();
            case 3:  return level3();
            default: throw new IllegalArgumentException("No question bank for level " + level);
        }
    }

    private static List<Maker> level1() {
        return Arrays.asList(
            riddle("I have keys but open no locks, and space but no room. What am I?",
                    "keyboard|a keyboard", "You type on me."),
            riddle("I have hands but I cannot clap. What am I?",
                    "clock|a clock|watch|a watch", "Look at me to know the time."),
            riddle("What gets wetter the more it dries?",
                    "towel|a towel", "You use it after a bath."),
            number("What is 6 x 7?", 42, "Six sevens."),
            number("What comes next: 2, 4, 8, 16, ?", 32, "Each number doubles."),
            number("What is 15 + 28?", 43, "Add the tens first, then the ones."),
            code("Java: which method does a program start running from?",
                    "main|main()", "public static void ____(String[] args)"),
            code("Java: which primitive data type stores only true or false?",
                    "boolean", "Named after George Boole."),
            code("Java: which keyword declares a 32-bit whole number variable?",
                    "int", "Short for integer.")
        );
    }

    private static List<Maker> level2() {
        return Arrays.asList(
            riddle("The more of me you take, the more you leave behind. What am I?",
                    "footsteps|footstep|steps|step", "Think about walking."),
            riddle("I answer you without a mouth and hear you without ears. What am I?",
                    "echo|an echo", "Shout in a valley."),
            riddle("I have a neck but no head. What am I?",
                    "bottle|a bottle|shirt|a shirt", "You might drink from me."),
            number("Java: int a = 7 / 2;  What is the value of a?", 3,
                    "Integer division drops the decimal part."),
            number("Java: int r = 17 % 5;  What is the value of r?", 2,
                    "% gives the remainder."),
            number("What comes next: 3, 6, 11, 18, 27, ?", 38,
                    "Look at the gaps between the numbers."),
            code("Java: which OOP concept hides data by making fields private and exposing getters and setters?",
                    "encapsulation", "It starts with 'en' and sounds like a capsule."),
            code("Java: which keyword stops a variable from being reassigned?",
                    "final", "The last word on its value."),
            code("Java: which keyword makes a member belong to the class instead of an object?",
                    "static", "main() has it.")
        );
    }

    private static List<Maker> level3() {
        return Arrays.asList(
            riddle("The more you take away from me, the bigger I get. What am I?",
                    "hole|a hole", "Dig."),
            riddle("I have cities but no houses, and rivers but no water. What am I?",
                    "map|a map", "Travellers carry me."),
            riddle("What can travel around the world while staying in a corner?",
                    "stamp|a stamp|postage stamp|a postage stamp", "Look at an envelope."),
            number("What is 2 to the power of 10?", 1024,
                    "Double it ten times, starting from 1."),
            number("Java: int s = 0; for (int i = 1; i <= 10; i++) s += i;  What is s?", 55,
                    "Add the numbers from 1 to 10."),
            number("What comes next: 1, 1, 2, 3, 5, 8, 13, ?", 21,
                    "Add the previous two."),
            code("Java: which keyword makes one class inherit from another?",
                    "extends", "Child class ____ Parent class."),
            code("Java: which keyword creates a new object?",
                    "new", "Three letters. Student s = ____ Student();"),
            code("Java: which keyword calls the parent class constructor?",
                    "super", "The parent is also called the ____class.")
        );
    }

    private static Maker riddle(String question, String answer, String hint) {
        return (digit, attempts) -> new RiddlePuzzle(question, answer, hint, digit, attempts);
    }

    private static Maker number(String question, int answer, String hint) {
        return (digit, attempts) -> new NumberPuzzle(question, answer, hint, digit, attempts);
    }

    private static Maker code(String question, String answer, String hint) {
        return (digit, attempts) -> new CodeLockPuzzle(question, answer, hint, digit, attempts);
    }
}