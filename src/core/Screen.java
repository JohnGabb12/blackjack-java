// core/Screen.java
package core;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.Arrays;
import utils.*;

/*

abstract class Screen is a screen class to be used to display consistent console render.
It uses UIObjects to display content.

 */
public abstract class Screen {

    /*
    
    Screen properties:
    - Point screen_size : Point containing x & y to determine width and height of the screen.

     */
    private final Point screen_size;

    /*
    
    Constructor.

     */
    public Screen(Point screen_size) {
        if (screen_size == null) {
            throw new IllegalArgumentException("screen_width cannot be empty.");
        }
        this.screen_size = screen_size;
    }

    /*
    
    Getter.
    
     */
    public Point getSize() {
        return this.screen_size;
    }

    /*
    
    static void renderScreen(Screen screen, UIObject[] ui_objects) a static method to render a screen.
    It uses characters in replace of pixels.
    - Screen screen         : The screen to be used.
    - UIObject[] ui_objects : It contains UIObjects to be used to render contents.
    
     */
    public static void renderScreen(Screen screen, UIObject[] ui_objects) {
        if (screen == null) {
            return;
        }

        Point current_screen_size = screen.getSize(); // Get the size of the screen.
        if (current_screen_size == null || current_screen_size.x <= 0 || current_screen_size.y <= 0) {
            return;
        }

        Display.clearScreen(); // Clear the screen

        int screen_width = current_screen_size.x;
        int screen_height = current_screen_size.y;

        char[][] buffer = new char[screen_height][screen_width]; // Contains the characters in 2D like pixels.
        for (int row = 0; row < screen_height; row++) {          // Fills the pixels with empty characters.
            Arrays.fill(buffer[row], ' ');
        }

        if (ui_objects != null) {
            for (UIObject obj : ui_objects) {
                if (obj == null) {
                    continue;
                }

                String content = obj.getContent();      // Content to display.
                Point pos = obj.getPosition();          // Position of the UIObject.
                Point2D.Float anchor = obj.getAnchor(); // Anchor of the UIObject.
                Point offset = obj.getOffset();         // Offset of the UIObject.

                // Dont display anything if it any of these doesnt exist.
                if (content == null || content.isEmpty() || pos == null || anchor == null || offset == null) {
                    continue;
                }

                String[] lines = content.lines().toArray(String[]::new); // Get the rows of the string.
                int max_width = Display.maxLengthOfLine(content);        // Get max length of line.
                int object_height = lines.length;                        // Get the object height.

                // Calculate the anchor.
                int anchor_y = Math.round(object_height * anchor.y);
                int anchor_x = Math.round(max_width * anchor.x);

                // Calculate the starting position using the offset and the anchor.
                int base_y = pos.y + offset.y - anchor_y;
                int base_x = pos.x + offset.x - anchor_x;

                for (int y_offset = 0; y_offset < object_height; y_offset++) {
                    int y = base_y + y_offset;     // Get the current row index of the buffer.
                    if (y < 0 || y >= screen_height) {
                        continue;
                    }

                    String line = lines[y_offset]; // Get the row of the object of the current index.

                    for (int x_offset = 0; x_offset < line.length(); x_offset++) {
                        char ch = line.charAt(x_offset);    // Get the character of the line of the buffer.

                        if (!obj.isOpaque() && ch == ' ') { // Check if the object is not opaque and character is empty.
                            continue;
                        }

                        int x = base_x + x_offset;          // Get the character of the object of the current index.
                        if (x >= 0 && x < screen_width) {
                            buffer[y][x] = ch;              // Replace character (or pixel).
                        }
                    }
                }
            }
        }

        StringBuilder output = new StringBuilder(screen_height * (screen_width + 1)); // Create StringBuilder to build the string using the buffer.
        for (int row = 0; row < screen_height; row++) {
            output.append(buffer[row]).append('\n');
        }
        System.out.print(output);
    }

    /*
    
    void Page() is the default method which contains the contents of the screen.
    You can render multiple times here. This method can be replaced.
    
     */
    protected void Page() {
        Screen.renderScreen(this,
                new UIObject[]{
                    UIObject.create(this.screen_size.x / 2, this.screen_size.y / 2, "default")
                });
    }

    /*
    
    void displayScreen() is the entrance method of the screen to access the logic of the Page method.
    It must not contain any rendering and can be left alone to let it handle the Page call.

    */
    public void displayScreen() {
        Page();
        Display.awaitEnter();
    }
}
