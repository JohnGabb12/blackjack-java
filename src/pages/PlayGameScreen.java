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

enum GameStandings {
    PLAYER,
    TIE,
    DEALER
};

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

    public Card getLatestCard() {
        return this.cards.getLast();
    }

    public int[] Value() {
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

    public int highestValue() {
        int[] current_value = this.Value();
        if (current_value[1] > 21) {
            return current_value[0];
        }
        return current_value[1];
    }

    public String renderCards() {
        return Card.getStackedCards(cards.toArray(Card[]::new), 5, 0);
    }
}

public class PlayGameScreen extends Screen {

    private final Card[] deck_cards = new Card[52];
    private final Stack<Card> shuffled_stack = new Stack<>();
    private final Hand dealer_hand = new Hand();
    private final Hand player_hand = new Hand();

    private boolean player_turn = false;
    private boolean player_stand = false;

    private final String you_win_banner = """
⠀⠀⠀⠘⣿⣿⡀⣿⣿⡇⠀⠀⠀⣰⣾⣿⣿⣷⡄⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠘⣿⣿⠀⣼⣿⣧⢀⣿⣿⠁⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣧⢸⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⢻⣿⣧⣿⣿⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⣿⣿⣿⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣸⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠘⣿⣿⣿⡇⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⡇⣿⣿⣿⢸⣿⡟⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢻⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⢸⣿⣿⠀⠀⠀⢸⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⣸⣿⣿⠀⠀⠀⢸⣿⣿⢀⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⠛⣿⣿⣿⠇⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⡇⣿⣿⣿⠀⠀⠀⠀
⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠙⢿⣿⣿⡿⠃⠀⠀⠀⠈⠿⣿⣿⣿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⠀⣿⣿⣿⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⣿⣿⡇⢹⣿⣿⠀⠀⠀⠀
    """;

    private final String you_lose_banner = """
⠀⢲⣶⡆⢰⣶⡖⠀⠀⠀⣰⣶⣶⣶⣶⡄⠀⠀⠀⣶⣶⠀⣶⣶⡆⠀⠀⠀⠀⠀⠀⠀⠀⢰⣶⣶⠀⠀⠀⠀⠀⢀⣶⣶⣶⣶⣦⠀⠀⠀⢠⣶⣶⣶⣶⡄⠀⠀⠀⣶⣶⣶⣶⡆⠀
⠀⠘⣿⣿⣾⣿⠃⠀⠀⠀⣿⣿⡇⢹⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠈⣿⣿⠀⠀⠀⢸⣿⣧⠸⠿⠟⠀⠀⠀⣿⣿⡏⠉⠁⠀
⠀⠀⢻⣿⣿⡟⠀⠀⠀⠀⣿⣿⡇⢸⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠀⣿⣿⠀⠀⠀⠈⢿⣿⣿⣦⠀⠀⠀⠀⣿⣿⣷⣶⡆⠀
⠀⠀⠘⣿⣿⠇⠀⠀⠀⠀⣿⣿⡇⢸⣿⡇⠀⠀⠀⣿⣿⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⢸⣿⣿⠀⣿⣿⠀⠀⠀⣠⣤⡌⢿⣿⣷⠀⠀⠀⣿⣿⡏⠉⠁⠀
⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⣇⣼⣿⡇⠀⠀⠀⣿⣿⣄⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣀⣀⠀⠀⠀⢸⣿⣿⣠⣿⣿⠀⠀⠀⢹⣿⣧⣸⣿⣿⠀⠀⠀⣿⣿⣧⣤⣤⠀
⠀⠀⠀⠿⠿⠀⠀⠀⠀⠀⠘⠻⠿⠿⠛⠀⠀⠀⠀⠙⠻⠿⠿⠛⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⠿⠿⠿⠿⠇⠀⠀⠀⠛⠿⠿⠟⠃⠀⠀⠀⠈⠻⠿⠿⠟⠃⠀⠀⠀⠿⠿⠿⠿⠿⠀
    """;

    private final String tie_banner = """
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⣿⣿⡏⠉⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠉⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣶⣶⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠛⠛⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
    """;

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

        this.player_turn = true;
    }

    public PlayGameScreen(Point screen_size) {
        super(screen_size);
        InitializeCardDeck();
    }

    private final UIObject dealer_ui_object = new UIObject(
            new Point(this.getSize().x / 2, 0),
            "",
            new Point(0, 2),
            new Point2D.Float(0.5f, 0.0f)
    );
    private final UIObject player_ui_object = new UIObject(
            new Point(this.getSize().x / 2, this.getSize().y),
            "",
            new Point(),
            new Point2D.Float(0.5f, 0.7f)
    );

    private final UIObject dealer_score = UIObject.create(this.getSize().x / 2, 1, "0").setAnchor(new Point2D.Float(0.5f, 0.0f));
    private final UIObject player_score = UIObject.create(this.getSize().x / 2, (this.getSize().y / 2) + 5, "0").setAnchor(new Point2D.Float(0.5f, 0.0f));

    private final List<UIObject> screen_ui = new ArrayList<>(List.of(
            dealer_ui_object,
            player_ui_object,
            UIObject.create(this.getSize().x, 0, "|\n".repeat(this.getSize().y)).setOffset(new Point(-1, 0)),
            UIObject.create(this.getSize().x / 2, 0, "Dealer Hand:").setAnchor(new Point2D.Float(0.5f, 0.0f)),
            UIObject.create(this.getSize().x / 2, (this.getSize().y / 2) + 4, "Your Hand:").setAnchor(new Point2D.Float(0.5f, 0.0f)),
            dealer_score,
            player_score
    ));

    private String getValueStringHand(int[] current_value) {
        String dealer_string = String.valueOf(current_value[0]);

        if (current_value[0] != current_value[1]) {
            if (current_value[0] > 21 && current_value[1] > 21) {
                dealer_string = "Bust";
            } else if (current_value[1] > 21) {
                dealer_string = String.valueOf(current_value[0]);
            } else if (current_value[0] == 21 || current_value[1] == 21) {
                dealer_string = "Blackjack";
            } else {
                dealer_string = String.valueOf(current_value[0]) + "/" + String.valueOf(current_value[1]);
            }
        } else {
            if (current_value[0] > 21) {
                dealer_string = "Bust";
            } else if (current_value[0] == 21) {
                dealer_string = "Blackjack";
            }
        }
        return dealer_string;
    }

    @Override
    protected void Page() {
        InitializeGame();

        GameStandings game_standing = null;

        while (this.player_turn) {

            int[] current_dealer_value = dealer_hand.Value();
            int[] current_player_value = player_hand.Value();

            String current_dealer_string = getValueStringHand(current_dealer_value);
            String current_player_string = getValueStringHand(current_player_value);

            dealer_score.setContent(current_dealer_string);
            player_score.setContent(current_player_string);

            String dealer_hand_rendered = dealer_hand.renderCards();
            String player_hand_rendered = player_hand.renderCards();

            dealer_ui_object.setContent(dealer_hand_rendered);
            player_ui_object.setContent(player_hand_rendered);

            Screen.renderScreen(this, screen_ui.toArray(UIObject[]::new));

            if ("Bust".equals(current_player_string) || "Jackpot".equals(current_dealer_string)) {
                this.player_turn = false;
                game_standing = GameStandings.DEALER;
                break;
            } else if ("Bust".equals(current_dealer_string) || "Jackpot".equals(current_player_string)) {
                this.player_turn = false;
                game_standing = GameStandings.PLAYER;
                break;
            }

            if (dealer_hand.highestValue() >= 17) {
                this.player_turn = false;
                if (dealer_hand.highestValue() < player_hand.highestValue()) {
                    game_standing = GameStandings.PLAYER;
                    break;
                } else if (dealer_hand.highestValue() > player_hand.highestValue()) {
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

                    boolean is_hit = Display.match(got_input, new String[]{
                        "hit", "h", "hi", "hitt", "hhit", "hhi", "it", "itt"
                    });
                    boolean is_stand = Display.match(got_input, new String[]{
                        "stand", "stan", "sta", "st", "s", "and", "tand", "standd", "stadd", "staand", "sstand", "staa", "nd", "ss", "sst"
                    });

                    if (is_hit || is_stand) {
                        input_valid = true;
                        if (is_stand) {
                            this.player_stand = true;
                            screen_ui.add(UIObject.create(this.getSize().x / 2, this.getSize().y, " Press enter to continue ").setAnchor(new Point2D.Float(0.5f, 1)).setOpaque(true));
                            dealer_hand.getLatestCard().flipCard();
                        } else {
                            player_hand.AddCard(DrawCard().flipCard());
                        }
                    }
                }
            } else {
                Display.awaitEnter();
                dealer_hand.AddCard(DrawCard().flipCard());
            }
        }
        Display.awaitEnter();


        screen_ui.clear();
        UIObject standing_obj = UIObject.create(this.getSize().x / 2, this.getSize().y / 2, "").setAnchor(new Point2D.Float(0.5f, 0.5f));
        screen_ui.add(standing_obj);
        screen_ui.add(UIObject.create(this.getSize().x / 2, this.getSize().y, " Press enter to continue ").setAnchor(new Point2D.Float(0.5f, 1f)).setOpaque(true));
        switch (game_standing) {
            case GameStandings.DEALER ->
                standing_obj.setContent(you_lose_banner);
            case GameStandings.PLAYER ->
                standing_obj.setContent(you_win_banner);
            case GameStandings.TIE ->
                standing_obj.setContent(tie_banner);
            case null ->
                throw new AssertionError("null standings");
            default ->
                throw new AssertionError("standings a problem"); // what
        }
        Screen.renderScreen(this, screen_ui.toArray(UIObject[]::new));
    }
}
