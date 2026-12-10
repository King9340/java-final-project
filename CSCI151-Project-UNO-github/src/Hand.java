import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A player's hand of cards.
 *
 * <p>Keeping the hand in its own class keeps the card list and the small
 * queries used by the rules (size, empty, contains a color) in one place.
 * The hand can contain any subclass of {@link NumberCard}.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class Hand {

    private final List<NumberCard> cards = new ArrayList<>();

    /**
     * Adds a card to the hand.
     *
     * @param card card to add
     */
    public void add(NumberCard card) {
        if (card != null) {
            cards.add(card);
        }
    }

    /**
     * Removes a specific card from the hand.
     *
     * @param card card to remove
     * @return true when the card was in the hand
     */
    public boolean remove(NumberCard card) {
        return cards.remove(card);
    }

    /**
     * @param index zero-based position in the hand
     * @return the card at that position
     */
    public NumberCard get(int index) {
        return cards.get(index);
    }

    /**
     * @return number of cards in the hand
     */
    public int size() {
        return cards.size();
    }

    /**
     * @return true when the hand has no cards
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Checks whether the hand contains a card of the given color. Wild cards
     * have the color WILD, so they never count as a match for a game color.
     *
     * @param color color to look for
     * @return true when at least one card has that color
     */
    public boolean hasColor(Color color) {
        for (NumberCard card : cards) {
            if (card.getColor() == color) {
                return true;
            }
        }
        return false;
    }

    /**
     * @return a read-only view of the cards, in hand order
     */
    public List<NumberCard> getCards() {
        return Collections.unmodifiableList(cards);
    }
}
