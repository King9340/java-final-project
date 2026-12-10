/**
 * Wild Draw Four Card: the player chooses a new color, the next player draws
 * four cards and loses their turn.
 *
 * <p>Like the plain Wild Card, it may only be played when the player has no
 * card of the current game color (project rule). Stacking is not allowed, so
 * the next player cannot answer with another Wild Draw Four.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class WildDrawFourCard extends WildCard {

    @Override
    protected void applyWildEffect(Game game) {
        game.drawCardsForNextPlayer(4);
        game.setSkipNextPlayer(true);
    }

    @Override
    public String toString() {
        return "Wild Draw Four";
    }
}
