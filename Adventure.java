import java.io.PrintStream;
import java.util.Scanner;

public class Adventure {
    public static void main(String[] args) {
        run(new Scanner(System.in), System.out);
    }

    static void run(Scanner input, PrintStream output) {
        output.println("Aurora Campus Adventure");
        output.println("A strange light has appeared over the quiet campus.");
        output.println();
        output.println("1. Visit the old observatory");
        output.println("2. Explore the winter greenhouse");
        Integer firstChoice = readChoice(input, output, 2);
        if (firstChoice == null) {
            return;
        }

        if (firstChoice == 1) {
            output.println();
            output.println("At the observatory, a beacon pulses above the rooftops.");
            output.println("1. Decode its shifting star pattern");
            output.println("2. Send a greeting through the transmitter");
            Integer choice = readChoice(input, output, 2);
            if (choice == null) {
                return;
            }
            if (choice == 1) {
                output.println();
                output.println("ENDING: THE CARTOGRAPHER OF DAWN");
                output.println("You map the beacon's pattern and guide its light safely across the sky.");
            } else {
                output.println();
                output.println("ENDING: THE BEACON'S FRIEND");
                output.println("A warm reply fills the observatory. You and the distant visitors begin a new friendship.");
            }
            return;
        }

        output.println();
        output.println("In the greenhouse, silver frost covers a bed of glowing seedlings.");
        output.println("1. Repair the damaged warming lamps");
        output.println("2. Carry a seedling to the observatory beacon");
        Integer choice = readChoice(input, output, 2);
        if (choice == null) {
            return;
        }
        if (choice == 1) {
            output.println();
            output.println("ENDING: THE CAMPUS KEEPER");
            output.println("The greenhouse blooms again, and generations of students enjoy your living legacy.");
            return;
        }

        output.println();
        output.println("The seedling glows brighter as you reach the observatory.");
        output.println("1. Plant it beside the beacon");
        output.println("2. Use its light to answer the beacon");
        Integer finalChoice = readChoice(input, output, 2);
        if (finalChoice == null) {
            return;
        }
        output.println();
        if (finalChoice == 1) {
            output.println("ENDING: THE CAMPUS KEEPER");
            output.println("The seedling takes root beneath the beacon, joining campus life with the stars.");
        } else {
            output.println("ENDING: THE BEACON'S FRIEND");
            output.println("The beacon answers the seedling's glow. A new friendship begins among the stars.");
        }
    }

    private static Integer readChoice(Scanner input, PrintStream output, int maximum) {
        while (true) {
            output.print("Choose 1 or 2: ");
            if (!input.hasNextLine()) {
                output.println();
                output.println("Input ended. The adventure pauses here.");
                return null;
            }

            String line = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= maximum) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
                // Invalid input is handled by the retry message below.
            }
            output.println("Please enter a number from 1 to " + maximum + ".");
        }
    }
}
