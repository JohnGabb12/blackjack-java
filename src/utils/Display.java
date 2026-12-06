// utils/Display.java
package utils;

import java.io.IOException;
import java.util.Scanner;

/*

class Display is the class contianing static method utilities used around the project.
It contains methods which are either for the console, string formatting, or user input.

 */
public class Display {

    // Scanner SCANNER is used for user input.
    private static final Scanner SCANNER = new Scanner(System.in);

    /*

    String centerStringWidth(String text, int width) centers the text in its x-axis by adding paddings.
    - String text : The text to center
    - int width   : The width of the overall string.

     */
    public static String centerStringWidth(String text, int width) {
        String[] lines = text.split("\n");          // Get each lines.

        for (int i = 0; i < lines.length; i++) {    // Loop through each lines.

            // Checker so that it prunes off lines longer than the width.
            if (lines[i].length() < width) {

                int left_padding = (width - lines[i].length()) / 2; // Calculate left padding.
                lines[i] = " ".repeat(left_padding) + lines[i];     // Use repeat to apply padding to each line.
            }
        }

        return String.join("\n", lines); // Combine then return.
    }

    /*

    String centerStringHeight(String text, int height) centers the text in its y-axis by adding new lines.
    - String text : The text to center
    - int height  : The height of the overall string.

     */
    public static String centerStringHeight(String text, int height) {
        int lines_length = text.split("\n").length;             // Get line count.
        int total_padding = Math.max(0, height - lines_length); // Current empty spaces between height and the string.
        int top_padding = total_padding / 2;                    // Calculate the padding to add.
        return "\n".repeat(top_padding) + text
                + "\n".repeat(total_padding - top_padding);     // Append the paddings in both top and bottom.
    }

    /*

    String centerString(String text, int width, int height) centers the text in its x-axis and y-axis by adding new lines and spcaes.
    It uses the centerStringHeight() and the centerStringWidth() to acheive this.
    - String text : The text to center
    - int width   : The width of the overall string.
    - int height  : The height of the overall string.

     */
    public static String centerString(String text, int width, int height) {
        return centerStringHeight(centerStringWidth(text, width), height);
    }

    /*

    void clearScreen() clears the screen by checking the os of the terminal then applying appropriate commands using ProcessBuilder.
    Appends 50 new lines if an error occured.

     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            for (int i = 0; i < 50; i++) {
                System.out.println(); // fallback
            }
        }
    }

    public static int maxLengthOfLine(String text) {
        if (text == null) {
            return 0;
        }
        return text.lines().mapToInt(String::length).max().orElse(0);
    }

    public static boolean match(String text, String[] match_texts) {
        boolean matches = false;
        for (String item : match_texts) {
            if (item != null && item.equals(text)) {
                matches = true;
                break;
            }
        }
        return matches;
    }

    public static void display(String text) {
        System.out.println(text);
    }

    public static String ask(String question) {
        System.out.print(question + ": ");
        return SCANNER.nextLine();
    }

    public static void awaitEnter() {
        SCANNER.nextLine();
    }
}
