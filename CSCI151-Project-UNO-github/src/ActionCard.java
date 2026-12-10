/**
 * Common behavior for colored Action Cards: Skip, Reverse and Draw Two.
 *
 * <p>Action cards follow the color rule: they may be played when their color
 * matches the game color. In addition, the project rules give one exception:
 * the player who acts right after a Skip / Reverse / Draw Two may play another
 * card of the same action type in any color.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public abstract class ActionCard extends NumberCard {

    protected ActionCard(Color color) {
        super(color, -1);
    }

    @Override
    public boolean isLegal(NumberCard topCard, Color gameColor, Hand hand) {
        return getColor() == gameColor || isSameAction(topCard);
    }

    /**
     * @param topCard the card on top of the discard pile
     * @return true when the top card is the same kind of action card, which
     *         allows playing this card in any color
     */
    protected abstract boolean isSameAction(NumberCard topCard);

    /**
     * @return the name used when printing this action card
     */
    protected abstract String getActionName();

    @Override
    public String toString() {
        return getColor().getDisplayName() + " " + getActionName();
    }
}
