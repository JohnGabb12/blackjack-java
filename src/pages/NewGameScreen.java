// pages/NewGameScreen.java
package pages;

import core.*;
import java.awt.Point;
import utils.*;

/*

class NewGameScreen is the opening screen for the blackjack application.

 */
public class NewGameScreen extends Screen {

    /*

    Constructor.

     */
    public NewGameScreen(Point screen_size) {
        super(screen_size);
    }

    /*

    String BLACKJACK_GAME_BANNER contains the title displayed on the opening screen.

     */
    public static final String BLACKJACK_GAME_BANNER = """
⢰⣶⣶⣶⣦⡀⠀⠀⣶⣶⠀⠀⠀⠀⠀⣶⣶⣶⣆⠀⠀⠀⣠⣶⣶⣦⡄⠀⠀⣶⣶⢀⣶⡶⠀⠀⠀⠀⠀⣶⣶⡆⠀⠀⣶⣶⣶⣆⠀⠀⠀⣠⣶⣶⣦⡄⠀⠀⣶⣶⢀⣶⡶⠀⠀⠀⠀
⢸⣿⡇⢹⣿⡇⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⡿⣿⣿⠀⠀⠀⣿⣿⠈⣿⣿⠀⠀⣿⣿⣸⣿⡇⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⣿⡿⣿⣿⠀⠀⠀⣿⣿⠈⣿⣿⠀⠀⣿⣿⣸⣿⡇⠀⠀⠀⠀
⢸⣿⣷⣾⣟⠁⠀⠀⣿⣿⠀⠀⠀⠀⢠⣿⡇⣿⣿⠀⠀⠀⣿⣿⠀⠉⠉⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⢠⣿⡇⣿⣿⠀⠀⠀⣿⣿⠀⠉⠉⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀
⢸⣿⡇⢹⣿⡇⠀⠀⣿⣿⠀⠀⠀⠀⢸⣿⣇⣸⣿⡆⠀⠀⣿⣿⠀⣶⣶⠀⠀⣿⣿⢻⣿⡄⠀⠀⣿⣿⡇⣿⣿⡇⠀⢸⣿⣇⣸⣿⡆⠀⠀⣿⣿⠀⣶⣶⠀⠀⣿⣿⢻⣿⡄⠀⠀⠀⠀
⢸⣿⣇⣼⣿⠇⠀⠀⣿⣿⣀⣀⠀⠀⢸⣿⡟⢻⣿⡇⠀⠀⣿⣿⣠⣿⡿⠀⠀⣿⣿⠸⣿⣧⠀⠀⢻⣿⣇⣿⣿⠁⠀⢸⣿⡟⢻⣿⡇⠀⠀⣿⣿⣠⣿⡿⠀⠀⣿⣿⠸⣿⣧⠀⠀⠀⠀
⠘⠛⠛⠛⠋⠀⠀⠀⠛⠛⠛⠛⠀⠀⠛⠛⠀⠘⠛⠃⠀⠀⠈⠛⠛⠛⠁⠀⠀⠛⠛⠀⠛⠛⠂⠀⠀⠙⠛⠛⠁⠀⠀⠛⠛⠀⠘⠛⠃⠀⠀⠈⠛⠛⠛⠁⠀⠀⠛⠛⠀⠛⠛⠂⠀⠀⠀                                        
            """;

    /*

    void page() renders the opening banner and instructions.

     */
    @Override
    protected void page() {
        String centered_text = Display.centerString(BLACKJACK_GAME_BANNER + "\n\n\nPress Enter to Start.\nCtrl + C to exit", getSize().x, getSize().y);

        UIObject[] ui_objects = new UIObject[]{
            new UIObject(new Point(0, 0), centered_text)
        };

        Screen.renderScreen(this, ui_objects);
    }
}
