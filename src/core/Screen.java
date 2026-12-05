// core/Screen.java
package core;

import utils.*;

public abstract class Screen {
    
    private final ScreenSize screen_size;

    public Screen(ScreenSize screen_size) {
        if (screen_size == null) {
            throw new IllegalArgumentException("screen_width cannot be empty.");
        }
        this.screen_size = screen_size;
    }

    public ScreenSize getSize() {
        return this.screen_size;
    }

    protected void Page() {
        System.out.print("default");
    }

    public void displayScreen() {
        Display.clearScreen();
        Page();
        Display.awaitEnter();
    }
}
