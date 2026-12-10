/**
 * Wild Card: the player chooses a new game color.
 *
 * <p>Task 5 of the project says a wild card may only be played when the player
 * has no card of the current game color. When played, the player chooses a new
 * color (the same color is allowed).</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class WildCard extends NumberCard {

    public WildCard() {
        super(Color.WILD, -1);
    }

    /**
     * A wild card is legal only when the hand contains no card of the current
     * game color. The top card does not matter for this check.
     */
    @Override
    public boolean isLegal(NumberCard topCard, Color gameColor, Hand hand) {
        return !hand.hasColor(gameColor);
    }

    @Override
    public void applyEffect(Game game) {
        Color chosen = game.chooseColorForCurrentPlayer();
        game.setGameColor(chosen);
        applyWildEffect(game);
    }

    /**
     * Hook for subclasses that do more than change the color. The plain Wild
     * Card does nothing extra.
     *
     * @param game the game being played
     */
    protected void applyWildEffect(Game game) {
        // Nothing else to do for a plain Wild Card.
    }

    @Override
    public String toString() {
        return "Wild";
    }
}
