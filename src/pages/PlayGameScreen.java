// pages/PlayGameScreen.java
package pages;

import core.*;

public class PlayGameScreen extends Screen {

    private final Card[] deck_cards = new Card[52];

    private void InitializeCardDeck() {
        int card_cursor = 0;
        for (int suite = 1; suite <= 4; suite++) {
            for (int i = 2; i < 11; i++) {
                this.deck_cards[card_cursor++] = new Card(suite, String.valueOf(i), i, false);
            }
            this.deck_cards[card_cursor++] = new Card(suite, "J", 10, false);
            this.deck_cards[card_cursor++] = new Card(suite, "Q", 10, false);
            this.deck_cards[card_cursor++] = new Card(suite, "K", 10, false);
            this.deck_cards[card_cursor++] = new Card(suite, "A", 11, true);
        }
    }

    public PlayGameScreen(ScreenSize screen_size) {
        super(screen_size);
        InitializeCardDeck();
    }

    @Override
    protected void Page() {
        for (Card i : this.deck_cards) {
            System.out.printf("%s %s\n", i.getSuite(), i.getRank());
        }
    }
}
