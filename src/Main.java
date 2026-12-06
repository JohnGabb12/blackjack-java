import java.awt.Point;
import pages.*;

public class Main {
    public static final Point SCREEN_SIZE = new Point(80,25);
    
    public static int repeats = 0;

    private static void game() {
        NewGameScreen s = new NewGameScreen(SCREEN_SIZE);
        PlayGameScreen p = new PlayGameScreen(SCREEN_SIZE);

        s.displayScreen();
        p.displayScreen();

        if (repeats > 1000) {
            return;
        }
        game();
    }

    public static void main(String[] args) {
        game();
    }
}
