/**
 * Draw Two Card: the next player draws two cards and loses their turn.
 *
 * <p>The project rules do not allow stacking, so the next player cannot answer
 * a Draw Two with another Draw Two; the turn is simply skipped after drawing.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class DrawTwoCard extends ActionCard {

    public DrawTwoCard(Color color) {
        super(color);
    }

    @Override
    protected boolean isSameAction(NumberCard topCard) {
        return topCard instanceof DrawTwoCard;
    }

    @Override
    protected String getActionName() {
        return "Draw Two";
    }

    @Override
    public void applyEffect(Game game) {
        super.applyEffect(game);
        game.drawCardsForNextPlayer(2);
        game.setSkipNextPlayer(true);
    }
}
