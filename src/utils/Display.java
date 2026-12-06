// utils/Display.java
package utils;

import java.io.IOException;
import java.util.Scanner;

public class Display {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static String centerStringWidth(String text, int width) {
        String[] lines = text.split("\n");

        for (int i = 0; i < lines.length; i++) {
            if (lines[i].length() < width) {
                int left_padding = (width - lines[i].length()) / 2;
                lines[i] = " ".repeat(left_padding) + lines[i];
            }
        }

        return String.join("\n", lines);
    }

    public static String centerStringHeight(String text, int height) {
        int lines_length = text.split("\n").length;
        int total_padding = Math.max(0, height - lines_length);
        int top_padding = total_padding / 2;
        return "\n".repeat(top_padding) + text
                + "\n".repeat(total_padding - top_padding);
    }

    public static String centerString(String text, int width, int height) {
        return centerStringHeight(centerStringWidth(text, width), height);
    }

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
