/**
 * Reverse Card: the direction of play is reversed.
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class ReverseCard extends ActionCard {

    public ReverseCard(Color color) {
        super(color);
    }

    @Override
    protected boolean isSameAction(NumberCard topCard) {
        return topCard instanceof ReverseCard;
    }

    @Override
    protected String getActionName() {
        return "Reverse";
    }

    @Override
    public void applyEffect(Game game) {
        super.applyEffect(game);
        game.reverseDirection();
    }
}
