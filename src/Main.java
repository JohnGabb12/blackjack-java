import java.awt.Point;
import pages.*;

public class Main {
    public static final Point SCREEN_SIZE = new Point(80,25);
    
    public static void main(String[] args) {
        NewGameScreen s = new NewGameScreen(SCREEN_SIZE);
        // System.out.print(s.getSize());
        s.displayScreen();
        PlayGameScreen p = new PlayGameScreen(SCREEN_SIZE);
        p.displayScreen();
    }
}
