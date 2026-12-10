import java.util.ArrayList;
import java.util.List;

/**
 * A player in the game. The game asks each player to choose a card, so human
 * and computer players can share the same turn logic and differ only in how
 * they make decisions.
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public abstract class Player {

    private final String name;
    private final Hand hand = new Hand();
    private final List<NumberCard> playedCards = new ArrayList<>();

    protected Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    /**
     * @return every card this player has played, in order (used by the report)
     */
    public List<NumberCard> getPlayedCards() {
        return playedCards;
    }

    /**
     * Adds a card to this player's hand.
     *
     * @param card card to add
     */
    public void addCard(NumberCard card) {
        hand.add(card);
    }

    /**
     * Draws cards from the deck into this player's hand.
     *
     * @param deck  deck to draw from
     * @param count how many cards to draw
     * @return the cards actually drawn (fewer than count if the deck runs out)
     */
    public List<NumberCard> drawCards(Deck deck, int count) {
        List<NumberCard> drawn = new ArrayList<>();
        for (int i = 0; i < count && !deck.isEmpty(); i++) {
            NumberCard card = deck.draw();
            hand.add(card);
            drawn.add(card);
        }
        return drawn;
    }

    /**
     * Remembers a played card for the end-of-game report.
     *
     * @param card card that was played
     */
    public void recordPlay(NumberCard card) {
        playedCards.add(card);
    }

    /**
     * @return true when this player has exactly one card left
     */
    public boolean hasUno() {
        return hand.size() == 1;
    }

    /**
     * @return true when this player has no cards left
     */
    public boolean hasWon() {
        return hand.isEmpty();
    }

    /**
     * Chooses a card to play. Only cards in {@code legalCards} may be returned.
     *
     * @param legalCards cards that are legal right now
     * @param game       the game, for context
     * @return the chosen card
     */
    public abstract NumberCard chooseCard(List<NumberCard> legalCards, Game game);

    /**
     * Chooses a color after playing a wild card.
     *
     * @param game the game, for context
     * @return one of RED, GREEN, BLUE, YELLOW
     */
    public abstract Color chooseColor(Game game);

    /**
     * Decides whether to play a card that was just drawn. The default is yes;
     * the human player is asked.
     *
     * @param card the drawn card (already legal)
     * @param game the game, for context
     * @return true to play the card
     */
    public boolean wantsToPlayDrawnCard(NumberCard card, Game game) {
        return true;
    }
}
