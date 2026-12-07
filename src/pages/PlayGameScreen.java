// pages/PlayGameScreen.java
package pages;

import core.*;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import utils.*;

/*

enum GameStandings represents the possible outcomes of a blackjack round.

 */
enum GameStandings {
    PLAYER,
    TIE,
    DEALER
}

/*

class Hand manages a collection of cards for either the player or the dealer.

 */
class Hand {

    /*

    Hand properties:
    - List<Card> cards : The cards currently held in this hand.

     */
    private List<Card> cards;

    /*

    Constructor.

     */
    public Hand() {
        this.cards = new ArrayList<>();
    }

    /*

    void addCard(Card card) adds a card to the hand.
    - Card card : The card to add.

     */
    public void addCard(Card card) {
        this.cards.add(card);
    }

    /*

    void discardHand() clears all cards from the hand.

     */
    public void discardHand() {
        this.cards.clear();
        this.cards = new ArrayList<>();
    }

    /*

    Card getLatestCard() gets the most recently added card in the hand.

     */
    public Card getLatestCard() {
        return this.cards.getLast();
    }

    /*

    int[] getValue() calculates the low and high ace totals of visible cards in the hand.

     */
    public int[] getValue() {
        int[] current_value = new int[2];
        for (Card card : this.cards) {
            if (card.is_hidden) {
                continue;
            }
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

    /*

    int highestValue() gets the highest valid hand value without exceeding 21 when possible.

     */
    public int highestValue() {
        int[] current_value = this.getValue();
        if (current_value[1] > PlayGameScreen.BLACKJACK_VALUE) {
            return current_value[0];
        }
        return current_value[1];
    }

    /*

    String renderCards() renders the hand's cards as stacked console text.

     */
    public String renderCards() {
        return Card.getStackedCards(cards.toArray(Card[]::new), 5, 0);
    }
}

/*

class PlayGameScreen runs the blackjack gameplay screen, deck, hands, and win/loss display.

 */
public class PlayGameScreen extends Screen {

    /*

    PlayGameScreen constants:
    - int DECK_SIZE          : Total number of cards in a standard deck.
    - int BLACKJACK_VALUE    : Target score for blackjack.
    - int DEALER_STAND_VALUE : Minimum score at which the dealer stands.
    - String[] HIT_INPUTS    : Accepted user inputs for hitting.
    - String[] STAND_INPUTS  : Accepted user inputs for standing.

     */
    private static final int DECK_SIZE = 52;
    static final int BLACKJACK_VALUE = 21;
    private static final int DEALER_STAND_VALUE = 17;
    private static final String[] HIT_INPUTS = new String[]{
        "hit", "h", "hi", "hitt", "hhit", "hhi", "it", "itt"
    };
    private static final String[] STAND_INPUTS = new String[]{
        "stand", "stan", "sta", "st", "s", "and", "tand", "standd", "stadd", "staand", "sstand", "staa", "nd", "ss", "sst"
    };

    /*

    PlayGameScreen properties:
    - Card[] DECK_CARDS          : Full 52-card deck.
    - Stack<Card> SHUFFLED_STACK : Shuffled draw pile for the round.
    - Hand DEALER_HAND           : The dealer's current hand.
    - Hand PLAYER_HAND           : The player's current hand.
    - boolean player_turn        : Whether the round loop is active.
    - boolean player_stand       : Whether the player has chosen to stand.

     */
    private final Card[] DECK_CARDS = new Card[DECK_SIZE];
    private final Stack<Card> SHUFFLED_STACK = new Stack<>();
    private final Hand DEALER_HAND = new Hand();
    private final Hand PLAYER_HAND = new Hand();

    private boolean player_turn = false;
    private boolean player_stand = false;

    /*

    Result banners displayed at the end of a round.

     */
    private static final String YOU_WIN_BANNER = """
⠀⠀⠀⠘⣿⣿⡀⣿⣿⡇⠀⠀⠀⣰⣾⣿⣿⣷⡄⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠘⣿⣿⠀⣼⣿⣧⢀⣿⣿⠁⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣧⢸⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⢻⣿⣧⣿⣿⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⣿⣿⣿⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣸⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠘⣿⣿⣿⡇⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⡇⣿⣿⣿⢸⣿⡟⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢻⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⣸⣿⣿⠀⠀⠀⢸⣿⣿⢀⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⠛⣿⣿⣿⠇⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⡇⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠙⢿⣿⣿⡿⠃⠀⠀⠀⠈⠿⣿⣿⣿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⠀⣿⣿⣿⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⡇⢹⣿⣿⠀⠀⠀⠀
    """;

    private static final String YOU_LOSE_BANNER = """
⠀⢲⣶⡆⢰⣶⡖⠀⠀⠀⣰⣶⣶⣶⣶⡄⠀⠀⠀⣶⣶⠀⣶⣶⡆⠀⠀⠀⠀⠀⠀⠀⠀⢰⣶⣶⠀⠀⠀⠀⠀⢀⣶⣶⣶⣶⣦⠀⠀⠀⢠⣶⣶⣶⣶⡄⠀⠀⠀⣶⣶⣶⣶⡆⠀
⠀⠘⣿⣿⣾⣿⠃⠀⠀⠀⣿⣿⡇⢹⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠈⣿⣿⠀⠀⠀⢸⣿⣧⠸⠿⠟⠀⠀⠀⣿⣿⡏⠉⠁⠀
⠀⠀⢻⣿⣿⡟⠀⠀⠀⠀⣿⣿⡇⢸⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠀⣿⣿⠀⠀⠀⠈⢿⣿⣿⣦⠀⠀⠀⠀⣿⣿⣷⣶⡆⠀
⠀⠀⠘⣿⣿⠇⠀⠀⠀⠀⣿⣿⡇⢸⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠀⣿⣿⠀⠀⠀⣠⣤⡌⢿⣿⣷⠀⠀⠀⣿⣿⡏⠉⠁⠀
⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⣇⣼⣿⡇⠀⠀⠀⣿⣿⣄⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣀⣀⠀⠀⠀⢸⣿⣿⣠⣿⣿⠀⠀⠀⢹⣿⣧⣸⣿⣿⠀⠀⠀⣿⣿⣧⣤⣤⠀
⠀⠀⠀⠿⠿⠀⠀⠀⠀⠀⠘⠻⠿⠿⠛⠀⠀⠀⠀⠙⠻⠿⠿⠛⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⠿⠿⠿⠿⠇⠀⠀⠀⠛⠿⠿⠟⠃⠀⠀⠀⠈⠻⠿⠿⠟⠃⠀⠀⠀⠿⠿⠿⠿⠿⠀
    """;

    private static final String TIE_BANNER = """
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⣿⣿⡏⠉⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠉⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣶⣶⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠛⠛⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    """;

    /*

    void shuffleIntoStack() shuffles DECK_CARDS into SHUFFLED_STACK.

     */
    private void shuffleIntoStack() {
        List<Card> temp_list = new ArrayList<>(List.of(DECK_CARDS));
        Collections.shuffle(temp_list);

        SHUFFLED_STACK.clear();
        for (Card card : temp_list) {
            SHUFFLED_STACK.push(card);
        }
    }

    /*

    Card drawCard() draws the top card from SHUFFLED_STACK, or returns null if empty.

     */
    private Card drawCard() {
        if (SHUFFLED_STACK.isEmpty()) {
            return null;
        }
        return SHUFFLED_STACK.pop();
    }

    /*

    void initializeCardDeck() populates DECK_CARDS with all 52 playing cards.

     */
    private void initializeCardDeck() {
        int card_cursor = 0;
        for (int suit = 1; suit <= 4; suit++) {
            for (int i = 2; i < 11; i++) {
                this.DECK_CARDS[card_cursor++] = new Card(suit, String.valueOf(i), i, false);
            }
            this.DECK_CARDS[card_cursor++] = new Card(suit, "J", 10, false);
            this.DECK_CARDS[card_cursor++] = new Card(suit, "Q", 10, false);
            this.DECK_CARDS[card_cursor++] = new Card(suit, "K", 10, false);
            this.DECK_CARDS[card_cursor++] = new Card(suit, "A", 11, true);
        }
    }

    /*

    void initializeGame() resets hands, shuffles the deck, and deals the opening cards.

     */
    private void initializeGame() {
        DEALER_HAND.discardHand();
        PLAYER_HAND.discardHand();
        shuffleIntoStack();

        Card[] initial_cards = new Card[]{
            drawCard(),
            drawCard(),
            drawCard(),
            drawCard()
        };

        initial_cards[0].is_hidden = false;
        initial_cards[1].is_hidden = false;
        DEALER_HAND.addCard(initial_cards[0]);
        PLAYER_HAND.addCard(initial_cards[1]);

        initial_cards[3].is_hidden = false;
        DEALER_HAND.addCard(initial_cards[2]);
        PLAYER_HAND.addCard(initial_cards[3]);

        this.player_turn = true;
    }

    /*

    Constructor.

     */
    public PlayGameScreen(Point screen_size) {
        super(screen_size);
        initializeCardDeck();
    }

    /*

    Screen UIObjects for hands, scores, and labels.

     */
    private final UIObject DEALER_UI_OBJECT = new UIObject(
            new Point(this.getSize().x / 2, 0),
            "",
            new Point(0, 2),
            new Point2D.Float(0.5f, 0.0f)
    );
    private final UIObject PLAYER_UI_OBJECT = new UIObject(
            new Point(this.getSize().x / 2, this.getSize().y),
            "",
            new Point(),
            new Point2D.Float(0.5f, 0.7f)
    );

    private final UIObject DEALER_SCORE = UIObject.create(this.getSize().x / 2, 1, "0").setAnchor(new Point2D.Float(0.5f, 0.0f));
    private final UIObject PLAYER_SCORE = UIObject.create(this.getSize().x / 2, (this.getSize().y / 2) + 5, "0").setAnchor(new Point2D.Float(0.5f, 0.0f));

    private final List<UIObject> SCREEN_UI = new ArrayList<>(List.of(
            DEALER_UI_OBJECT,
            PLAYER_UI_OBJECT,
            UIObject.create(this.getSize().x / 2, 0, "Dealer Hand:").setAnchor(new Point2D.Float(0.5f, 0.0f)),
            UIObject.create(this.getSize().x / 2, (this.getSize().y / 2) + 4, "Your Hand:").setAnchor(new Point2D.Float(0.5f, 0.0f)),
            DEALER_SCORE,
            PLAYER_SCORE
    ));

    /*

    String getValueStringHand(int[] current_value) formats a hand's value array into a display string.
    - int[] current_value : Two-element array containing low and high hand totals.

     */
    private String getValueStringHand(int[] current_value) {
        String hand_value_string = String.valueOf(current_value[0]);

        if (current_value[0] != current_value[1]) {
            if (current_value[0] > BLACKJACK_VALUE && current_value[1] > BLACKJACK_VALUE) {
                hand_value_string = "Bust";
            } else if (current_value[0] == BLACKJACK_VALUE || current_value[1] == BLACKJACK_VALUE) {
                hand_value_string = "Blackjack";
            } else if (current_value[1] > BLACKJACK_VALUE) {
                hand_value_string = String.valueOf(current_value[0]);
            } else {
                hand_value_string = String.valueOf(current_value[0]) + "/" + String.valueOf(current_value[1]);
            }
        } else {
            if (current_value[0] > BLACKJACK_VALUE) {
                hand_value_string = "Bust";
            } else if (current_value[0] == BLACKJACK_VALUE) {
                hand_value_string = "Blackjack";
            }
        }
        return hand_value_string;
    }

    /*

    void page() runs the blackjack gameplay loop and renders the outcome banner.

     */
    @Override
    protected void page() {
        initializeGame();

        GameStandings game_standing = null;

        while (this.player_turn) {

            int[] current_dealer_value = DEALER_HAND.getValue();
            int[] current_player_value = PLAYER_HAND.getValue();

            String current_dealer_string = getValueStringHand(current_dealer_value);
            String current_player_string = getValueStringHand(current_player_value);

            DEALER_SCORE.setContent(current_dealer_string);
            PLAYER_SCORE.setContent(current_player_string);

            String dealer_hand_rendered = DEALER_HAND.renderCards();
            String player_hand_rendered = PLAYER_HAND.renderCards();

            DEALER_UI_OBJECT.setContent(dealer_hand_rendered);
            PLAYER_UI_OBJECT.setContent(player_hand_rendered);

            Screen.renderScreen(this, SCREEN_UI.toArray(UIObject[]::new));

            if ("Bust".equals(current_player_string) || "Blackjack".equals(current_dealer_string)) {
                this.player_turn = false;
                game_standing = GameStandings.DEALER;
                break;
            } else if ("Bust".equals(current_dealer_string) || "Blackjack".equals(current_player_string)) {
                this.player_turn = false;
                game_standing = GameStandings.PLAYER;
                break;
            }

            if (DEALER_HAND.highestValue() >= DEALER_STAND_VALUE) {
                this.player_turn = false;
                if (DEALER_HAND.highestValue() < PLAYER_HAND.highestValue()) {
                    game_standing = GameStandings.PLAYER;
                    break;
                } else if (DEALER_HAND.highestValue() > PLAYER_HAND.highestValue()) {
                    game_standing = GameStandings.DEALER;
                    break;
                }
                game_standing = GameStandings.TIE;
                break;
            }

            if (!this.player_stand) {
                boolean input_valid = false;
                while (!input_valid) {
                    String got_input = Display.ask("Hit or Stand?").strip().toLowerCase();

                    boolean is_hit = Display.match(got_input, HIT_INPUTS);
                    boolean is_stand = Display.match(got_input, STAND_INPUTS);

                    if (is_hit || is_stand) {
                        input_valid = true;
                        if (is_stand) {
                            this.player_stand = true;
                            SCREEN_UI.add(UIObject.create(this.getSize().x / 2, this.getSize().y, " Press enter to continue ").setAnchor(new Point2D.Float(0.5f, 1)).setOpaque(true));
                            DEALER_HAND.getLatestCard().flipCard();
                        } else {
                            PLAYER_HAND.addCard(drawCard().flipCard());
                        }
                    }
                }
            } else {
                Display.awaitEnter();
                DEALER_HAND.addCard(drawCard().flipCard());
            }
        }
        Display.awaitEnter();

        SCREEN_UI.clear();
        UIObject standing_obj = UIObject.create(this.getSize().x / 2, this.getSize().y / 2, "").setAnchor(new Point2D.Float(0.5f, 0.5f));
        SCREEN_UI.add(standing_obj);
        SCREEN_UI.add(UIObject.create(this.getSize().x / 2, this.getSize().y, " Press enter to continue ").setAnchor(new Point2D.Float(0.5f, 1f)).setOpaque(true));
        switch (game_standing) {
            case GameStandings.DEALER ->
                standing_obj.setContent(YOU_LOSE_BANNER);
            case GameStandings.PLAYER ->
                standing_obj.setContent(YOU_WIN_BANNER);
            case GameStandings.TIE ->
                standing_obj.setContent(TIE_BANNER);
            case null ->
                throw new AssertionError("null standings");
            default ->
                throw new AssertionError("standings a problem");
        }
        Screen.renderScreen(this, SCREEN_UI.toArray(UIObject[]::new));
    }
}
