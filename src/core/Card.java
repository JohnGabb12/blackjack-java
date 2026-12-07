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
    - int suit       : The card suit index.
    - String rank    : The card rank.
    - int value      : The card base value.
    - boolean isAce  : Whether the card can have ace values.
    - boolean hidden : Whether the card is face down.

     */
    private final int suit;
    private final String rank;
    private final int value;
    private final boolean isAce;
    public boolean isHidden;

    /*

    Constructor.

     */
    public Card(int suit, String rank, int value, boolean isAce) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
        this.isAce = isAce;
        this.isHidden = true;
    }

    /*

    String getSuit() gets the card suit name.

     */
    public String getSuit() {
        return new String[]{"", "Spades", "Diamonds", "Hearts", "Clubs"}[(this.suit <= 4) ? Math.max(0, this.suit) : 0];
    }

    /*

    String getRank() gets the card rank.

     */
    public String getRank() {
        return this.rank;
    }

    /*

    int[] getValue() gets the possible values for the card.

     */
    public int[] getValue() {
        if (this.isAce) {
            return new int[]{1, 11};
        } else {
            return new int[]{this.value};
        }
    }

    /*

    Card flipCard() toggles whether the card is face down or face up.

     */
    public Card flipCard() {
        this.isHidden = !this.isHidden;
        return this;
    }

    /*

    String getCard() renders the full-size card.

     */
    public String getCard() {
        String cardString = "+" + "-".repeat(12) + "+";
        cardString += "\n|" + (this.isHidden ? "/" : " ") + (this.isHidden ? "/".repeat(11) : (this.rank + " ".repeat(!(this.rank.equals("10")) ? 10 : 9))) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(12) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(12) + "|\n";
        cardString += new String[]{
            "",
            SuiteSymbols.getSPADE_SYMBOL(),
            SuiteSymbols.getDIAMOND_SYMBOL(),
            SuiteSymbols.getHEART_SYMBOL(),
            SuiteSymbols.getCLUB_SYMBOL()
        }[this.suit <= 4 ? Math.max(0, this.suit) : 0].lines().map(symbolLine -> {
            return "|" + (this.isHidden ? "/" : " ").repeat(3) + (this.isHidden ? "/".repeat(symbolLine.length()) : symbolLine) + (this.isHidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(12) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(12) + "|";
        cardString += "\n|" + (this.isHidden ? "/".repeat(11) : (" ".repeat(!(this.rank.equals("10")) ? 10 : 9) + this.rank)) + (this.isHidden ? "/" : " ") + "|";
        cardString += "\n+" + "-".repeat(12) + "+";

        return cardString;
    }

    /*

    String getSmallCard() renders the compact card.

     */
    public String getSmallCard() {
        String cardString = "+" + "-".repeat(10) + "+";
        cardString += "\n|" + (this.isHidden ? "/" : " ") + (this.isHidden ? "/".repeat(9) : (this.rank + " ".repeat(!(this.rank.equals("10")) ? 8 : 7))) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(10) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(10) + "|\n";
        cardString += new String[]{
            "",
            SuiteSymbols.getSPADE_SYMBOL_SMALL(),
            SuiteSymbols.getHEART_SYMBOL_SMALL(),
            SuiteSymbols.getDIAMOND_SYMBOL_SMALL(),
            SuiteSymbols.getCLUB_SYMBOL_SMALL()
        }[this.suit <= 4 ? Math.max(0, this.suit) : 0].lines().map(symbolLine -> {
            return "|" + (this.isHidden ? "/" : " ").repeat(3) + (this.isHidden ? "/".repeat(symbolLine.length()) : symbolLine) + (this.isHidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(10) + "|";
        cardString += "\n|" + (this.isHidden ? "/" : " ").repeat(10) + "|";
        cardString += "\n|" + (this.isHidden ? "/".repeat(9) : (" ".repeat(!(this.rank.equals("10")) ? 8 : 7) + this.rank)) + (this.isHidden ? "/" : " ") + "|";
        cardString += "\n+" + "-".repeat(10) + "+";

        return cardString;
    }

    /*

    static String getStackedCards(Card[] cardsToRender, int xOffset, int yOffset) renders cards in a stacked layout.
    - Card[] cardsToRender : Cards to render.
    - int xOffset          : Horizontal offset between cards.
    - int yOffset          : Vertical offset between cards.

     */
    public static String getStackedCards(Card[] cardsToRender, int xOffset, int yOffset) {
        if (cardsToRender == null || cardsToRender.length == 0) {
            return "";
        }

        String[][] rendered = new String[cardsToRender.length][];
        int cardHeight = 0;
        int cardWidth = 0;
        for (int i = 0; i < cardsToRender.length; i++) {
            rendered[i] = cardsToRender[i].getSmallCard().split("\n");
            cardHeight = Math.max(cardHeight, rendered[i].length);
            for (String line : rendered[i]) {
                cardWidth = Math.max(cardWidth, line.length());
            }
        }

        int rows = cardHeight + yOffset * (cardsToRender.length - 1);
        int cols = cardWidth + xOffset * (cardsToRender.length - 1);
        char[][] grid = new char[rows][cols];
        for (char[] row : grid) {
            Arrays.fill(row, ' ');
        }

        for (int i = 0; i < rendered.length; i++) {
            int top = i * yOffset;
            int left = i * xOffset;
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
