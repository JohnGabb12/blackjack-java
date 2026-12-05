// core/Screen.java
package core;

import java.awt.Point;
import java.util.Arrays;
import utils.*;

public abstract class Screen {

    private final Point screen_size;

    public Screen(Point screen_size) {
        if (screen_size == null) {
            throw new IllegalArgumentException("screen_width cannot be empty.");
        }
        this.screen_size = screen_size;
    }

    public Point getSize() {
        return this.screen_size;
    }

    public static void renderScreen(Screen screen, UIObject[] ui_objects) {
        Display.clearScreen();
        Point current_screen_size = screen.getSize();

        char[][] buffer = new char[current_screen_size.y][current_screen_size.x];
        for (int row = 0; row < current_screen_size.y; row++) {
            Arrays.fill(buffer[row], ' ');
        }

        if (ui_objects != null) {
            for (UIObject obj : ui_objects) {
                if (obj == null || obj.getContent() == null || obj.getContent() == null) {
                    continue;
                }

                String[] lines = obj.getContent().lines().toArray(String[]::new);

                for (int y_offset = 0; y_offset < lines.length; y_offset++) {
                    int y = obj.getPosition().y + y_offset;
                    if (y < 0 || y >= current_screen_size.y) {
                        continue;
                    }

                    String line = lines[y_offset];
                    for (int x_offset = 0; x_offset < line.length(); x_offset++) {
                        int x = obj.getPosition().x + x_offset;
                        if (x < 0 || x >= current_screen_size.x) {
                            continue;
                        }
                        buffer[y][x] = line.charAt(x);
                    }
                }
            }
        }

        StringBuilder output = new StringBuilder(current_screen_size.y * (current_screen_size.x + 1));
        for (int row = 0; row < current_screen_size.y; row++) {
            output.append(buffer[row]).append('\n');
        }
        System.out.print(output);
    }

    protected void Page() {
        Screen.renderScreen(this,
                new UIObject[]{
                    new UIObject(new Point(this.screen_size.x / 2, this.screen_size.y / 2),
                            "default"
                    ) {
            }});
    }

    public void displayScreen() {
        Display.clearScreen();
        Page();
        Display.awaitEnter();
    }
}
