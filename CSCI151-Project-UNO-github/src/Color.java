/**
 * The colors used by UNO cards.
 *
 * <p>WILD is only used by Wild cards (they have no printed color); the game
 * color that players must match is always one of RED, GREEN, BLUE, YELLOW.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public enum Color {

    RED("Red"),
    GREEN("Green"),
    BLUE("Blue"),
    YELLOW("Yellow"),
    WILD("Wild");

    private final String displayName;

    Color(String displayName) {
        this.displayName = displayName;
    }

    /**
     * @return the human friendly name, e.g. "Red"
     */
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * The four colors that can be chosen as the game color.
     *
     * @return a new array with RED, GREEN, BLUE, YELLOW (in that order)
     */
    public static Color[] playableColors() {
        return new Color[] {RED, GREEN, BLUE, YELLOW};
    }

    /**
     * Parses user input into a color. Accepts the first letter, the full name,
     * or the menu number (1-4). Returns null when the text is not a color.
     *
     * @param text raw text typed by the player
     * @return the matching color, or null if the text is invalid
     */
    public static Color fromInput(String text) {
        if (text == null) {
            return null;
        }
        String value = text.trim().toLowerCase();
        switch (value) {
            case "r":
            case "red":
            case "1":
                return RED;
            case "g":
            case "green":
            case "2":
                return GREEN;
            case "b":
            case "blue":
            case "3":
                return BLUE;
            case "y":
            case "yellow":
            case "4":
                return YELLOW;
            default:
                return null;
        }
    }
}
