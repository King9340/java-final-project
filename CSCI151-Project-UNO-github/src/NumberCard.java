/**
 * Base class for every card in the game: Number Cards, Action Cards and Wild
 * Cards.
 *
 * <p>Task 3 of the project requires the Action Card class and the Wild Card
 * class to be subclasses of this class, so that one {@code ArrayList<NumberCard>}
 * can hold the whole deck and a single version of shuffle/draw works for all
 * cards. This class therefore stores the common state (color and number) and
 * provides the default behavior for a plain number card.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class NumberCard {

    private final Color color;
    private final int number; // 0-9 for number cards, -1 for action/wild cards

    /**
     * Creates a card.
     *
     * @param color  printed color of the card
     * @param number number 0-9, or a negative value for non-number cards
     */
    public NumberCard(Color color, int number) {
        this.color = color;
        this.number = number;
    }

    public Color getColor() {
        return color;
    }

    public int getNumber() {
        return number;
    }

    /**
     * @return true when this card is a plain number card (0-9)
     */
    public boolean isNumberCard() {
        return number >= 0;
    }

    /**
     * Checks whether this card may be played on top of {@code topCard} while
     * the current game color is {@code gameColor}.
     *
     * <p>Number cards follow the rule from Task 1: the card must have the same
     * color, or the same number as the previous number card. Action and Wild
     * cards override this method with their own rules.</p>
     *
     * @param topCard   the card on top of the discard pile (may be null at start)
     * @param gameColor the color players currently must match
     * @param hand      the hand of the player who wants to play this card
     * @return true if the move is legal
     */
    public boolean isLegal(NumberCard topCard, Color gameColor, Hand hand) {
        if (color == gameColor) {
            return true;
        }
        // Same number is only meaningful when the top card is a number card.
        return topCard != null && topCard.isNumberCard() && topCard.getNumber() == number;
    }

    /**
     * Applies this card's effect to the game. A plain number card only updates
     * the game color (same color stays, a different color switches the color).
     *
     * @param game the game being played
     */
    public void applyEffect(Game game) {
        game.setGameColor(color);
    }

    @Override
    public String toString() {
        return color.getDisplayName() + " " + number;
    }
}
