// pages/NewGameScreen.java
package pages;

import core.*;
import java.awt.Point;
import utils.*;

public class NewGameScreen extends Screen {

    public NewGameScreen(Point screen_size) {
        super(screen_size);
    }

    public static final String BLACKJACK_GAME_BANNER = """
⢰⣶⣶⣶⣦⡀⠀⠀⣶⣶⠀⠀⠀⠀⠀⣶⣶⣶⣆⠀⠀⠀⣠⣶⣶⣦⡄⠀⠀⣶⣶⢀⣶⡶⠀⠀⠀⠀⠀⣶⣶⡆⠀⠀⣶⣶⣶⣆⠀⠀⠀⣠⣶⣶⣦⡄⠀⠀⣶⣶⢀⣶⡶⠀⠀⠀⠀
⢸⣿⡇⢹⣿⡇⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⡿⣿⣿⠀⠀⠀⣿⣿⠈⣿⣿⠀⠀⣿⣿⣸⣿⡇⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⣿⡿⣿⣿⠀⠀⠀⣿⣿⠈⣿⣿⠀⠀⣿⣿⣸⣿⡇⠀⠀⠀⠀
⢸⣿⣷⣾⣟⠁⠀⠀⣿⣿⠀⠀⠀⠀⢠⣿⡇⣿⣿⠀⠀⠀⣿⣿⠀⠉⠉⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⢠⣿⡇⣿⣿⠀⠀⠀⣿⣿⠀⠉⠉⠀⠀⣿⣿⣿⣿⠀⠀⠀⠀⠀
⢸⣿⡇⢹⣿⡇⠀⠀⣿⣿⠀⠀⠀⠀⢸⣿⣇⣸⣿⡆⠀⠀⣿⣿⠀⣶⣶⠀⠀⣿⣿⢻⣿⡄⠀⠀⣿⣿⡇⣿⣿⡇⠀⢸⣿⣇⣸⣿⡆⠀⠀⣿⣿⠀⣶⣶⠀⠀⣿⣿⢻⣿⡄⠀⠀⠀⠀
⢸⣿⣇⣼⣿⠇⠀⠀⣿⣿⣀⣀⠀⠀⢸⣿⡟⢻⣿⡇⠀⠀⣿⣿⣠⣿⡿⠀⠀⣿⣿⠸⣿⣧⠀⠀⢻⣿⣇⣿⣿⠁⠀⢸⣿⡟⢻⣿⡇⠀⠀⣿⣿⣠⣿⡿⠀⠀⣿⣿⠸⣿⣧⠀⠀⠀⠀
⠘⠛⠛⠛⠋⠀⠀⠀⠛⠛⠛⠛⠀⠀⠛⠛⠀⠘⠛⠃⠀⠀⠈⠛⠛⠛⠁⠀⠀⠛⠛⠀⠛⠛⠂⠀⠀⠙⠛⠛⠁⠀⠀⠛⠛⠀⠘⠛⠃⠀⠀⠈⠛⠛⠛⠁⠀⠀⠛⠛⠀⠛⠛⠂⠀⠀⠀                                        
            """;

    @Override
    protected void Page() {
        String centered_text = Display.centerString(BLACKJACK_GAME_BANNER + "\n\n\nPress Enter to Start.\nCtrl + C to exit", getSize().x, getSize().y);

        UIObject[] ui_objects = new UIObject[]{
            new UIObject(new Point(0,0), centered_text)
        };

        Screen.renderScreen(this, ui_objects);
    }
}
