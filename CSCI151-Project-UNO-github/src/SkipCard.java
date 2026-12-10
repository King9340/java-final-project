/**
 * Skip Card: the next player loses this turn.
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class SkipCard extends ActionCard {

    public SkipCard(Color color) {
        super(color);
    }

    @Override
    protected boolean isSameAction(NumberCard topCard) {
        return topCard instanceof SkipCard;
    }

    @Override
    protected String getActionName() {
        return "Skip";
    }

    @Override
    public void applyEffect(Game game) {
        super.applyEffect(game);      // the game color becomes this card's color
        game.setSkipNextPlayer(true); // and the next player is skipped
    }
}
