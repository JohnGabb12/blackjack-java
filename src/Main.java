import java.awt.Point;
import pages.*;

public class Main {
    public static final Point SCREEN_SIZE = new Point(80,25);
    
    private static void game() {
        NewGameScreen s = new NewGameScreen(SCREEN_SIZE);
        PlayGameScreen p = new PlayGameScreen(SCREEN_SIZE);

        s.displayScreen();
        p.displayScreen();

        game();
    }

    public static void main(String[] args) {
        game();
    }
}
