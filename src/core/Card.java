package core;

import assets.*;
import java.util.Arrays;
import java.util.stream.Collectors;

/*

class Card represents a playing card and renders it as console text.

 */
public class Card {

    /*

    Card properties:
    - int SUIT          : The card suit index.
    - String RANK       : The card rank.
    - int VALUE         : The card base value.
    - boolean IS_ACE    : Whether the card can have ace values.
    - boolean is_hidden : Whether the card is face down.

     */
    private final int SUIT;
    private final String RANK;
    private final int VALUE;
    private final boolean IS_ACE;
    public boolean is_hidden;

    /*

    Constructor.

     */
    public Card(int suit, String rank, int value, boolean is_ace) {
        this.SUIT = suit;
        this.RANK = rank;
        this.VALUE = value;
        this.IS_ACE = is_ace;
        this.is_hidden = true;
    }

    /*

    String getSuit() gets the card suit name.

     */
    public String getSuit() {
        return new String[]{"", "Spades", "Diamonds", "Hearts", "Clubs"}[(this.SUIT <= 4) ? Math.max(0, this.SUIT) : 0];
    }

    /*

    String getRank() gets the card rank.

     */
    public String getRank() {
        return this.RANK;
    }

    /*

    int[] getValue() gets the possible values for the card.

     */
    public int[] getValue() {
        if (this.IS_ACE) {
            return new int[]{1, 11};
        } else {
            return new int[]{this.VALUE};
        }
    }

    /*

    Card flipCard() toggles whether the card is face down or face up.

     */
    public Card flipCard() {
        this.is_hidden = !this.is_hidden;
        return this;
    }

    /*

    String getCard() renders the full-size card.

     */
    public String getCard() {
        String card_string = "+" + "-".repeat(12) + "+";
        card_string += "\n|" + (this.is_hidden ? "/" : " ") + (this.is_hidden ? "/".repeat(11) : (this.RANK + " ".repeat(!(this.RANK.equals("10")) ? 10 : 9))) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(12) + "|\n";
        card_string += new String[]{
            "",
            SuiteSymbols.getSpadeSymbol(),
            SuiteSymbols.getDiamondSymbol(),
            SuiteSymbols.getHeartSymbol(),
            SuiteSymbols.getClubSymbol()
        }[this.SUIT <= 4 ? Math.max(0, this.SUIT) : 0].lines().map(symbol_line -> {
            return "|" + (this.is_hidden ? "/" : " ").repeat(3) + (this.is_hidden ? "/".repeat(symbol_line.length()) : symbol_line) + (this.is_hidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (this.is_hidden ? "/".repeat(11) : (" ".repeat(!(this.RANK.equals("10")) ? 10 : 9) + this.RANK)) + (this.is_hidden ? "/" : " ") + "|";
        card_string += "\n+" + "-".repeat(12) + "+";

        return card_string;
    }

    /*

    String getSmallCard() renders the compact card.

     */
    public String getSmallCard() {
        String card_string = "+" + "-".repeat(10) + "+";
        card_string += "\n|" + (this.is_hidden ? "/" : " ") + (this.is_hidden ? "/".repeat(9) : (this.RANK + " ".repeat(!(this.RANK.equals("10")) ? 8 : 7))) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(10) + "|\n";
        card_string += new String[]{
            "",
            SuiteSymbols.getSpadeSymbolSmall(),
            SuiteSymbols.getHeartSymbolSmall(),
            SuiteSymbols.getDiamondSymbolSmall(),
            SuiteSymbols.getClubSymbolSmall()
        }[this.SUIT <= 4 ? Math.max(0, this.SUIT) : 0].lines().map(symbol_line -> {
            return "|" + (this.is_hidden ? "/" : " ").repeat(3) + (this.is_hidden ? "/".repeat(symbol_line.length()) : symbol_line) + (this.is_hidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (this.is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (this.is_hidden ? "/".repeat(9) : (" ".repeat(!(this.RANK.equals("10")) ? 8 : 7) + this.RANK)) + (this.is_hidden ? "/" : " ") + "|";
        card_string += "\n+" + "-".repeat(10) + "+";

        return card_string;
    }

    /*

    static String getStackedCards(Card[] cards_to_render, int x_offset, int y_offset) renders cards in a stacked layout.
    - Card[] cards_to_render : Cards to render.
    - int x_offset           : Horizontal offset between cards.
    - int y_offset           : Vertical offset between cards.

     */
    public static String getStackedCards(Card[] cards_to_render, int x_offset, int y_offset) {
        if (cards_to_render == null || cards_to_render.length == 0) {
            return "";
        }

        String[][] rendered = new String[cards_to_render.length][];
        int card_height = 0;
        int card_width = 0;
        for (int i = 0; i < cards_to_render.length; i++) {
            rendered[i] = cards_to_render[i].getSmallCard().split("\n");
            card_height = Math.max(card_height, rendered[i].length);
            for (String line : rendered[i]) {
                card_width = Math.max(card_width, line.length());
            }
        }

        int rows = card_height + y_offset * (cards_to_render.length - 1);
        int cols = card_width + x_offset * (cards_to_render.length - 1);
        char[][] grid = new char[rows][cols];
        for (char[] row : grid) {
            Arrays.fill(row, ' ');
        }

        for (int i = 0; i < rendered.length; i++) {
            int top = i * y_offset;
            int left = i * x_offset;
            for (int r = 0; r < rendered[i].length; r++) {
                String line = rendered[i][r];
                for (int c = 0; c < line.length(); c++) {
                    grid[top + r][left + c] = line.charAt(c);
                }
            }
        }

        String[] lines = new String[rows];
        for (int r = 0; r < rows; r++) {
            lines[r] = new String(grid[r]).stripTrailing();
        }
        return String.join("\n", lines);
    }
}
