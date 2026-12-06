import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class AdventureTest {
    public static void main(String[] args) {
        testAllRoutes();
        testInvalidInputRetries();
        testEndOfInput();
        System.out.println("All Adventure tests passed.");
    }

    private static void testAllRoutes() {
        assertContains(play("1\n1\n"), "ENDING: THE CARTOGRAPHER OF DAWN");
        assertContains(play("1\n2\n"), "ENDING: THE BEACON'S FRIEND");
        assertContains(play("2\n1\n"), "ENDING: THE CAMPUS KEEPER");
        assertContains(play("2\n2\n1\n"), "ENDING: THE CAMPUS KEEPER");
        assertContains(play("2\n2\n2\n"), "ENDING: THE BEACON'S FRIEND");
    }

    private static void testInvalidInputRetries() {
        String output = play("hello\n3\n1\n1\n");
        assertContains(output, "Please enter a number from 1 to 2.");
        assertContains(output, "ENDING: THE CARTOGRAPHER OF DAWN");
        assertEquals(2, countOccurrences(output, "Please enter a number from 1 to 2."));
    }

    private static void testEndOfInput() {
        String atFirstChoice = play("");
        assertContains(atFirstChoice, "Input ended. The adventure pauses here.");
        assertNotContains(atFirstChoice, "ENDING:");

        String atFinalChoice = play("2\n2\n");
        assertContains(atFinalChoice, "Input ended. The adventure pauses here.");
        assertNotContains(atFinalChoice, "ENDING:");
    }

    private static String play(String input) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        Adventure.run(new Scanner(input), output);
        output.flush();
        return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
    }

    private static int countOccurrences(String text, String value) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(value, index)) >= 0) {
            count++;
            index += value.length();
        }
        return count;
    }

    private static void assertContains(String text, String expected) {
        if (!text.contains(expected)) {
            throw new AssertionError("Expected output to contain: " + expected + "\nActual output:\n" + text);
        }
    }

    private static void assertNotContains(String text, String unexpected) {
        if (text.contains(unexpected)) {
            throw new AssertionError("Expected output not to contain: " + unexpected + "\nActual output:\n" + text);
        }
    }

    private static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
