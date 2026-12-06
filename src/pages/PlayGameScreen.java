// pages/PlayGameScreen.java
package pages;

import core.*;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import utils.*;

class Hand {
    private List<Card> cards;

    public Hand() {
        this.cards = new ArrayList<>();
    }

    public void AddCard(Card card) {
        this.cards.add(card);
    }

    public void DiscardHand() {
        this.cards.clear();
        this.cards = new ArrayList<>();
    }

    public int[] Value() {
        int[] current_value = new int[2];
        for (Card card : this.cards) {
            if (card.getValue().length > 1) {
                current_value[0] += card.getValue()[0];
                current_value[1] += card.getValue()[1];
            } else {
                current_value[0] += card.getValue()[0];
                current_value[1] += card.getValue()[0];
            }
        }
        return current_value;
    }

    public String RenderCards() {
        return Card.getStackedCards(cards.toArray(Card[]::new));
    }
}

public class PlayGameScreen extends Screen {

    private final Card[] deck_cards = new Card[52];
    private final Stack<Card> shuffled_stack = new Stack<>();
    private final Hand dealer_hand = new Hand();
    private final Hand player_hand = new Hand();

    private void ShuffleIntoStack() {
        List<Card> temp_list = new ArrayList<>(List.of(deck_cards));
        Collections.shuffle(temp_list);

        shuffled_stack.clear();
        for (Card card : temp_list) {
            shuffled_stack.push(card);
        }
    }

    private Card DrawCard() {
        if (shuffled_stack.isEmpty()) {
            return null;
        }
        return shuffled_stack.pop();
    }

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

    private void InitializeGame() {
        dealer_hand.DiscardHand();
        player_hand.DiscardHand();
        ShuffleIntoStack();

        Card[] got_cards = new Card[]{
            DrawCard(),
            DrawCard(),
            DrawCard(),
            DrawCard()
        };

        got_cards[0].is_hidden = false;
        got_cards[1].is_hidden = false;
        dealer_hand.AddCard(got_cards[0]);
        player_hand.AddCard(got_cards[1]);
        
        got_cards[3].is_hidden = false;
        dealer_hand.AddCard(got_cards[2]);
        player_hand.AddCard(got_cards[3]);
    }

    public PlayGameScreen(Point screen_size) {
        super(screen_size);
        InitializeCardDeck();
    }

    private final UIObject dealer_ui_object = new UIObject(new Point(this.getSize().x / 2, 0),"");
    private final UIObject player_ui_object = new UIObject(new Point(this.getSize().x / 2, 0),"");

    private final List<UIObject> screen_ui = new ArrayList<>(List.of(dealer_ui_object,player_ui_object));

    @Override
    protected void Page() {
        InitializeGame();
        String dealer_hand_rendered = dealer_hand.RenderCards();
        String player_hand_rendered = player_hand.RenderCards();

        screen_ui.add(new UIObject(new Point(this.getSize().x,0), "|\n".repeat(this.getSize().y), new Point(-1,0)));

        dealer_ui_object.setContent(dealer_hand_rendered).setOffset(new Point(-Display.maxLengthOfLine(dealer_hand_rendered) / 2, 0));
        player_ui_object.setContent(player_hand_rendered).setOffset(new Point(-Display.maxLengthOfLine(dealer_hand_rendered) / 2, (this.getSize().y / 2) + 3));

        Screen.renderScreen(this, screen_ui.toArray(UIObject[]::new));
    }
}
