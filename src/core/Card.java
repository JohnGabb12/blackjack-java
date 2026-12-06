package core;

import java.util.Arrays;
import java.util.stream.Collectors;

class SuiteSymbols {

    final static String SPADE_SYMBOL = """
⠀⢀⣴⣷⣄⠀
⢰⣿⣿⣿⣿⣷
⠀⠉⠼⠿⠌⠁
    """;

    final static String HEART_SYMBOL = """
⢰⣿⣷⣴⣿⣷
⠈⠻⣿⣿⡿⠋
⠀⠀⠈⠋⠀⠀
    """;

    final static String DIAMOND_SYMBOL = """
⠀⢀⣴⣷⣄⠀
⠐⢿⣿⣿⣿⠗
⠀⠀⠙⠟⠁⠀
    """;

    final static String CLUB_SYMBOL = """
⠀⠀⢾⣿⠆⠀
⢰⣿⣷⣷⣿⣷
⠀⠉⠥⠧⠍⠁
    """;

    final static String SPADE_SYMBOL_SMALL = """
⣠⣾⣷⣄
⠙⣫⣝⠋
    """;

    final static String HEART_SYMBOL_SMALL = """
⣾⣷⣾⣷
⠈⠻⠟⠁
    """;

    final static String DIAMOND_SYMBOL_SMALL = """
⣠⣾⣷⣄
⠙⢿⡿⠋
    """;

    final static String CLUB_SYMBOL_SMALL = """
⣀⢻⡟⣀
⠛⣹⣏⠛
    """;
}

public class Card {

    private final int suite;
    private final String rank;
    private final int value;
    private final boolean is_ace;
    public boolean is_hidden;

    public Card(int suite, String rank, int value, boolean is_ace) {
        this.suite = suite;
        this.rank = rank;
        this.value = value;
        this.is_ace = is_ace;
        this.is_hidden = true;
    }

    public String getSuite() {
        return new String[]{"", "Spades", "Diamonds", "Hearts", "Clubs"}[this.suite <= 4 ? Math.max(0, this.suite) : 0];
    }

    public String getRank() {
        return this.rank;
    }

    public int[] getValue() {
        if (is_ace) {
            return new int[]{1, 11};
        } else {
            return new int[]{this.value};
        }
    }

    public Card flipCard() {
        this.is_hidden = !this.is_hidden;
        return this;
    }

    public String getCard() {
        String card_string = "+" + "-".repeat(12) + "+";
        card_string += "\n|" + (is_hidden ? "/" : " ") + (is_hidden ? "/".repeat(11) : (this.rank + " ".repeat(!(this.rank.equals("10")) ? 10 : 9))) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(12) + "|\n";
        card_string += new String[]{
            "",
            SuiteSymbols.SPADE_SYMBOL,
            SuiteSymbols.DIAMOND_SYMBOL,
            SuiteSymbols.HEART_SYMBOL,
            SuiteSymbols.CLUB_SYMBOL
        }[this.suite <= 4 ? Math.max(0, this.suite) : 0].lines().map(symbol_lines -> {
            return "|" + (is_hidden ? "/" : " ").repeat(3) + (is_hidden ? "/".repeat(symbol_lines.length()) : symbol_lines) + (is_hidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(12) + "|";
        card_string += "\n|" + (is_hidden ? "/".repeat(11) : (" ".repeat(!(this.rank.equals("10")) ? 10 : 9) + this.rank)) + (is_hidden ? "/" : " ") + "|";
        card_string += "\n+" + "-".repeat(12) + "+";

        return card_string;
    }

    public String getSmallCard() {
        String card_string = "+" + "-".repeat(10) + "+";
        card_string += "\n|" + (is_hidden ? "/" : " ") + (is_hidden ? "/".repeat(9) : (this.rank + " ".repeat(!(this.rank.equals("10")) ? 8 : 7))) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(10) + "|\n";
        card_string += new String[]{
            "",
            SuiteSymbols.SPADE_SYMBOL_SMALL,
            SuiteSymbols.DIAMOND_SYMBOL_SMALL,
            SuiteSymbols.HEART_SYMBOL_SMALL,
            SuiteSymbols.CLUB_SYMBOL_SMALL
        }[this.suite <= 4 ? Math.max(0, this.suite) : 0].lines().map(symbol_lines -> {
            return "|" + (is_hidden ? "/" : " ").repeat(3) + (is_hidden ? "/".repeat(symbol_lines.length()) : symbol_lines) + (is_hidden ? "/" : " ").repeat(3) + "|";
        }).collect(Collectors.joining("\n"));
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (is_hidden ? "/" : " ").repeat(10) + "|";
        card_string += "\n|" + (is_hidden ? "/".repeat(9) : (" ".repeat(!(this.rank.equals("10")) ? 8 : 7) + this.rank)) + (is_hidden ? "/" : " ") + "|";
        card_string += "\n+" + "-".repeat(10) + "+";

        return card_string;
    }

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
