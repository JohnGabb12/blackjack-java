import core.*;
import pages.*;

public class Main {
    public static final ScreenSize SCREEN_SIZE = new ScreenSize(80,25);
    
    public static void main(String[] args) {
        NewGameScreen s = new NewGameScreen(SCREEN_SIZE);
        // System.out.print(s.getSize());
        s.displayScreen();
        PlayGameScreen p = new PlayGameScreen(SCREEN_SIZE);
        p.displayScreen();
    }
}
