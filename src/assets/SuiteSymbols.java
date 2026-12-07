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
    public static String getSPADE_SYMBOL() {
        return SPADE_SYMBOL;
    }

    public static String getHEART_SYMBOL() {
        return HEART_SYMBOL;
    }

    public static String getDIAMOND_SYMBOL() {
        return DIAMOND_SYMBOL;
    }

    public static String getCLUB_SYMBOL() {
        return CLUB_SYMBOL;
    }

    public static String getSPADE_SYMBOL_SMALL() {
        return SPADE_SYMBOL_SMALL;
    }

    public static String getHEART_SYMBOL_SMALL() {
        return HEART_SYMBOL_SMALL;
    }

    public static String getDIAMOND_SYMBOL_SMALL() {
        return DIAMOND_SYMBOL_SMALL;
    }

    public static String getCLUB_SYMBOL_SMALL() {
        return CLUB_SYMBOL_SMALL;
    }
}