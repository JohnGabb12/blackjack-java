
import java.awt.Point;
import pages.*;

/*

class Main is the entry point of the application

The current system recursively creates 1000 games.

 */
public class Main {

    // Point SCREEN_SIZE contains x and y character size instead of pixels.
    public static final Point SCREEN_SIZE = new Point(80, 25);

    /*
    
    void game(int repeat) creates a game with screens as scenes.
    Each screen uses the screen size to render them.

    - int repeat : Counts how many games to play.
    
     */
    private static void game(int repeat) {
        if (repeat <= 0) {
            return;
        }
        NewGameScreen new_game_screen = new NewGameScreen(SCREEN_SIZE);
        PlayGameScreen play_game_screen = new PlayGameScreen(SCREEN_SIZE);

        new_game_screen.displayScreen();
        play_game_screen.displayScreen();

        game(repeat - 1); 
    }

    /*
    
    void main(String[] args) is the main method.

     */
    public static void main(String[] args) {
        game(1000);
    }
}
