//assets/SuiteSymbols.java
package assets;

/*

class SuiteSymbols contains the console-art suit symbols used by Card.

 */
public class SuiteSymbols {

    /*

    Suit symbols.

     */
    private static final String SPADE_SYMBOL = """
⠀⢀⣴⣷⣄⠀
⢰⣿⣿⣿⣿⣷
⠀⠉⠼⠿⠌⠁
    """;

    private static final String HEART_SYMBOL = """
⢰⣿⣷⣴⣿⣷
⠈⠻⣿⣿⡿⠋
⠀⠀⠈⠋⠀⠀
    """;

    private static final String DIAMOND_SYMBOL = """
⠀⢀⣴⣷⣄⠀
⠐⢿⣿⣿⣿⠗
⠀⠀⠙⠟⠁⠀
    """;

    private static final String CLUB_SYMBOL = """
⠀⠀⢾⣿⠆⠀
⢰⣿⣷⣷⣿⣷
⠀⠉⠥⠧⠍⠁
    """;

    private static final String SPADE_SYMBOL_SMALL = """
⣠⣾⣷⣄
⠙⣫⣝⠋
    """;

    private static final String HEART_SYMBOL_SMALL = """
⣾⣷⣾⣷
⠈⠻⠟⠁
    """;

    private static final String DIAMOND_SYMBOL_SMALL = """
⣠⣾⣷⣄
⠙⢿⡿⠋
    """;

    private static final String CLUB_SYMBOL_SMALL = """
⣀⢻⡟⣀
⠛⣹⣏⠛
    """;

    /*

    Getter methods.

     */
    public static String getSpadeSymbol() {
        return SPADE_SYMBOL;
    }

    public static String getHeartSymbol() {
        return HEART_SYMBOL;
    }

    public static String getDiamondSymbol() {
        return DIAMOND_SYMBOL;
    }

    public static String getClubSymbol() {
        return CLUB_SYMBOL;
    }

    public static String getSpadeSymbolSmall() {
        return SPADE_SYMBOL_SMALL;
    }

    public static String getHeartSymbolSmall() {
        return HEART_SYMBOL_SMALL;
    }

    public static String getDiamondSymbolSmall() {
        return DIAMOND_SYMBOL_SMALL;
    }

    public static String getClubSymbolSmall() {
        return CLUB_SYMBOL_SMALL;
    }
}