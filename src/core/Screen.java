// core/Screen.java
package core;

import java.awt.Point;
import java.awt.geom.Point2D;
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
        if (screen == null) {
            return;
        }

        Point current_screen_size = screen.getSize();
        if (current_screen_size == null || current_screen_size.x <= 0 || current_screen_size.y <= 0) {
            return;
        }

        Display.clearScreen();

        int screen_width = current_screen_size.x;
        int screen_height = current_screen_size.y;

        char[][] buffer = new char[screen_height][screen_width];
        for (int row = 0; row < screen_height; row++) {
            Arrays.fill(buffer[row], ' ');
        }

        if (ui_objects != null) {
            for (UIObject obj : ui_objects) {
                if (obj == null) {
                    continue;
                }

                String content = obj.getContent();
                Point pos = obj.getPosition();
                Point2D.Float anchor = obj.getAnchor();
                Point offset = obj.getOffset();

                if (content == null || content.isEmpty() || pos == null || anchor == null || offset == null) {
                    continue;
                }

                boolean transparent_spaces = !obj.isOpaque();
                String[] lines = content.lines().toArray(String[]::new);
                int max_width = 0;
                for (String line : lines) {
                    if (line.length() > max_width) {
                        max_width = line.length();
                    }
                }

                int object_height = lines.length;
                int anchor_y = Math.round(object_height * anchor.y);
                int anchor_x = Math.round(max_width * anchor.x);
                int base_y = pos.y + offset.y - anchor_y;
                int base_x = pos.x + offset.x - anchor_x;

                for (int y_offset = 0; y_offset < object_height; y_offset++) {
                    int y = base_y + y_offset;
                    if (y < 0 || y >= screen_height) {
                        continue;
                    }

                    String line = lines[y_offset];
                    for (int x_offset = 0; x_offset < line.length(); x_offset++) {
                        char ch = line.charAt(x_offset);
                        if (transparent_spaces && ch == ' ') {
                            continue;
                        }

                        int x = base_x + x_offset;
                        if (x >= 0 && x < screen_width) {
                            buffer[y][x] = ch;
                        }
                    }
                }
            }
        }

        StringBuilder output = new StringBuilder(screen_height * (screen_width + 1));
        for (int row = 0; row < screen_height; row++) {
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
        Page();
        Display.awaitEnter();
    }
}
