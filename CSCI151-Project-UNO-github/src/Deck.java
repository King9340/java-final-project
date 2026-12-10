import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * The draw pile.
 *
 * <p>The deck contains the standard 108 UNO cards, the same composition used in
 * HW2 Problem 5 ({@code UnoDeck}):</p>
 * <ul>
 *   <li>each color: one 0, two of 1-9, two Skip, two Reverse, two Draw Two
 *       (25 cards per color, 100 total);</li>
 *   <li>four Wild and four Wild Draw Four (8 total).</li>
 * </ul>
 *
 * <p>Because every card is a {@link NumberCard}, one list holds number, action
 * and wild cards, and {@link #shuffle()} / {@link #draw()} have a single
 * implementation (project Task 3).</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class Deck {

    private final List<NumberCard> cards = new ArrayList<>();
    private final Random random;

    /**
     * Builds and shuffles a new standard deck.
     *
     * @param random source of randomness, shared with the game for repeatable
     *               runs when a seed is supplied
     */
    public Deck(Random random) {
        this.random = random;
        buildStandardDeck();
        Collections.shuffle(cards, random);
    }

    /**
     * Fills the deck with the 108 standard UNO cards.
     * The order matches HW2 Problem 5, although the deck is shuffled anyway.
     */
    private void buildStandardDeck() {
        Color[] colors = Color.playableColors();

        for (Color color : colors) {
            // One 0 per color.
            cards.add(new NumberCard(color, 0));

            // Two copies of 1 through 9.
            for (int number = 1; number <= 9; number++) {
                for (int copy = 0; copy < 2; copy++) {
                    cards.add(new NumberCard(color, number));
                }
            }

            // Two copies of each action card.
            for (int copy = 0; copy < 2; copy++) {
                cards.add(new SkipCard(color));
                cards.add(new ReverseCard(color));
                cards.add(new DrawTwoCard(color));
            }
        }

        // Four of each wild card.
        for (int copy = 0; copy < 4; copy++) {
            cards.add(new WildCard());
            cards.add(new WildDrawFourCard());
        }
    }

    /**
     * Shuffles the remaining cards.
     */
    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    /**
     * Puts cards back into the deck and shuffles again. Used when the starting
     * card is flipped and non-number cards have to be returned.
     *
     * @param returned cards to return to the deck
     */
    public void putBack(List<NumberCard> returned) {
        cards.addAll(returned);
        shuffle();
    }

    /**
     * Removes and returns the top card of the deck.
     *
     * @return the drawn card, or null when the deck is empty
     */
    public NumberCard draw() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * @return number of cards still in the deck
     */
    public int size() {
        return cards.size();
    }

    /**
     * @return true when there are no cards left to draw
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
