// pages/NewGameScreen.java
package pages;

import core.*;
import utils.*;

public class NewGameScreen extends Screen {

    public NewGameScreen(ScreenSize screen_size) {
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
        String centered_text = Display.centerString(BLACKJACK_GAME_BANNER + "\n\n\nPress Enter to Start.", getSize().width(), getSize().height());

        System.out.println(centered_text);
    }
}
