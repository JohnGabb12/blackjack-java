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

    String centerString(String text, int width, int height) centers the text in its x & y-axis by adding new lines and spcaes.
    It uses the centerStringHeight() and the centerStringWidth() to acheive this.
    - String text : The text to center
    - int width   : The width of the overall string.
    - int height  : The height of the overall string.

     */
    public static String centerString(String text, int width, int height) {
        return centerStringHeight(centerStringWidth(text, width), height);
    }

    /*

    void clearScreen() clears the screen by checking the os then applying appropriate commands using ProcessBuilder.
    Appends 50 new lines if an error occured as a fallback.

     */
    public static void clearScreen() {

        // Check for any errors.
        try {
            if (System.getProperty("os.name").contains("Windows")) { // MS Windows checker.
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); // Windows clear commands.
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();            // Mac and Linux.
            }
        } catch (IOException | InterruptedException e) { // Catch error but dont throw.
            for (int i = 0; i < 50; i++) {
                System.out.println(); // fallback
            }
        }
    }

    /*

    int maxLengthOfLine(String text) gets the max length of the lines in the text.
    Returns 0 if empty.
    - String text : the text to get the max line length out of.

     */
    public static int maxLengthOfLine(String text) {
        if (text == null) {
            return 0;
        }
        return text.lines().mapToInt(String::length).max().orElse(0);
    }

    /*
    
    boolean match(String text, String[] match_texts) checks if the text is a string in the string array.
    - String text          : The text to be matched.
    - String[] match_texts : The string array to be checked.

     */
    public static boolean match(String text, String[] match_texts) {
        for (String item : match_texts) {
            if (item != null && item.equals(text)) {
                return true;
            }
        }
        return false;
    }

    /*
    
    boolean display(String text) print() in a sense.
    - String text : text to display. 

     */
    public static void display(String text) {
        System.out.println(text);
    }

    /*
    
    String ask(String question) asks a user the question and asks for input.
    - String question : the question to ask before input.

     */
    public static String ask(String question) {
        System.out.print(question + ": ");
        return SCANNER.nextLine();
    }


    /*
    
    String awaitEnter() waits till the user presses the enter key.
    Uses the SCANNER to wait for the enter key.

     */
    public static void awaitEnter() {
        SCANNER.nextLine();
    }
}
