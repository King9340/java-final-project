import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The game controller: creates the players and the deck, runs the turn loop,
 * checks legal moves, applies card effects and decides the winner.
 *
 * <p>Rules implemented from the project handout:</p>
 * <ul>
 *   <li>4 players (the user plus 3 computers), 7 cards each, random first
 *       player, clockwise direction at the start;</li>
 *   <li>number cards: same color, or same number as the previous number
 *       card; a different color changes the game color;</li>
 *   <li>action cards: follow the color rule, with the handout's exception that
 *       another card of the same action may be played in any color;</li>
 *   <li>wild cards: only when the player has no card of the game color; the
 *       player chooses the new color;</li>
 *   <li>draw one card when no legal card is available; if that card is legal it
 *       may still be played; an empty deck ends the game in a draw;</li>
 *   <li>a player with one card left says "UNO"; the first player to empty
 *       their hand wins.</li>
 * </ul>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class Game {

    private final List<Player> players = new ArrayList<>();
    private final Deck deck;
    private final Random random;

    private int currentIndex;
    private int direction = 1;              // +1 = clockwise, -1 = counter-clockwise
    private Color gameColor;
    private NumberCard topCard;
    private boolean skipNext;
    private boolean gameOver;
    private boolean drawGame;
    private Player winner;

    /**
     * Creates a new game with a fresh shuffled deck and four players.
     */
    public Game() {
        this.random = new Random(resolveSeed());
        this.deck = new Deck(random);

        Scanner scanner = new Scanner(System.in);
        players.add(new HumanPlayer("You", scanner));
        players.add(new ComputerPlayer("Computer 1"));
        players.add(new ComputerPlayer("Computer 2"));
        players.add(new ComputerPlayer("Computer 3"));
    }

    /**
     * Supports {@code -Duno.seed=<number>} so a whole game can be replayed
     * exactly, which is useful when testing.
     */
    private static long resolveSeed() {
        String value = System.getProperty("uno.seed");
        if (value != null) {
            try {
                return Long.parseLong(value);
            } catch (NumberFormatException ignored) {
                // Fall through to a random seed.
            }
        }
        return System.nanoTime();
    }

    /**
     * Starts and plays one complete game, then prints the result and report.
     */
    public void start() {
        printWelcome();
        dealInitialCards();
        flipStartingCard();

        currentIndex = random.nextInt(players.size());
        System.out.println();
        System.out.println("The first player is: " + players.get(currentIndex).getName());

        while (!gameOver) {
            playTurn();
        }

        printResult();
        new GpaReport(players).print();
    }

    private void printWelcome() {
        System.out.println("============================================================");
        System.out.println("             CSCI 151 - Project UNO");
        System.out.println("============================================================");
        System.out.println("4 players: You and 3 computers. Each player starts with 7 cards.");
        System.out.println("Play a card that matches the top card's color or number.");
        System.out.println("Action cards must match the color (one exception: the same");
        System.out.println("action card may be played in any color).");
        System.out.println("Wild cards may only be played when you have no card of the");
        System.out.println("current game color. The first player to empty their hand wins.");
        System.out.println("============================================================");
    }

    /**
     * Deals seven cards to every player, one at a time.
     */
    private void dealInitialCards() {
        for (int round = 0; round < 7; round++) {
            for (Player player : players) {
                player.addCard(deck.draw());
            }
        }
    }

    /**
     * Turns over cards until a number card appears and uses it as the starting
     * top card. This gives the game a color and a number before the first turn.
     * (The handout does not specify a starting card, so this is the chosen
     * house rule.) Non-number cards that were turned over are put back into the
     * deck so the 108-card composition is preserved.
     */
    private void flipStartingCard() {
        List<NumberCard> skipped = new ArrayList<>();
        NumberCard card = deck.draw();
        while (card != null && !card.isNumberCard()) {
            skipped.add(card);
            card = deck.draw();
        }
        if (card == null) {
            throw new IllegalStateException("The deck does not contain a starting number card.");
        }
        if (!skipped.isEmpty()) {
            deck.putBack(skipped);
        }
        topCard = card;
        gameColor = card.getColor();
        System.out.println();
        System.out.println("Starting card: " + card);
        System.out.println("Game color: " + gameColor.getDisplayName());
    }

    /**
     * Plays one turn for the current player.
     */
    private void playTurn() {
        Player player = players.get(currentIndex);

        System.out.println();
        System.out.println("------------------------------------------------------------");
        System.out.println(turnLabel(player));
        System.out.println("Top card: " + topCard + "   |   Game color: " + gameColor.getDisplayName());
        printHandSizes();

        List<NumberCard> legalCards = findLegalCards(player);

        if (legalCards.isEmpty()) {
            System.out.println(player.getName() + " has no legal card and must draw.");
            if (player instanceof HumanPlayer) {
                ((HumanPlayer) player).printHand(Collections.emptyList());
            }

            if (deck.isEmpty()) {
                drawGame = true;
                gameOver = true;
                System.out.println("The deck is empty - the game is a draw.");
                return;
            }

            NumberCard drawn = deck.draw();
            player.addCard(drawn);
            System.out.println(player.getName() + " draws: " + drawn);

            if (isLegal(drawn, player) && player.wantsToPlayDrawnCard(drawn, this)) {
                playCard(player, drawn);
            } else {
                advanceTurn();
            }
            return;
        }

        NumberCard chosen = player.chooseCard(legalCards, this);
        playCard(player, chosen);
    }

    /**
     * Removes the played card from the hand, applies its effect and moves to
     * the next player. The win check happens before the effect so a player who
     * plays their last card wins immediately.
     *
     * @param player player who plays the card
     * @param card   card being played
     */
    private void playCard(Player player, NumberCard card) {
        assert isLegal(card, player) : "Illegal play by " + player.getName() + ": " + card;
        if (card instanceof WildCard) {
            // Independent check of the handout's wild-card restriction.
            assert !player.getHand().hasColor(gameColor)
                    : "Wild played while holding the game color: " + player.getName();
        }

        player.getHand().remove(card);
        topCard = card;
        player.recordPlay(card);
        System.out.println(player.getName() + " plays: " + card);

        if (player.hasWon()) {
            winner = player;
            gameOver = true;
            System.out.println(player instanceof HumanPlayer
                    ? "You have no cards left!"
                    : player.getName() + " has no cards left!");
            return;
        }

        if (player.hasUno()) {
            System.out.println(player instanceof HumanPlayer ? "You say UNO!" : player.getName() + " says UNO!");
        }

        card.applyEffect(this);

        if (drawGame) {
            gameOver = true;
            return;
        }

        advanceTurn();
    }

    /**
     * @param player player to inspect
     * @return every card in the player's hand that is legal right now
     */
    private List<NumberCard> findLegalCards(Player player) {
        List<NumberCard> legal = new ArrayList<>();
        for (NumberCard card : player.getHand().getCards()) {
            if (isLegal(card, player)) {
                legal.add(card);
            }
        }
        return legal;
    }

    /**
     * @param card   card to test
     * @param player player who would play it
     * @return true when the card may be played
     */
    private boolean isLegal(NumberCard card, Player player) {
        return card.isLegal(topCard, gameColor, player.getHand());
    }

    /**
     * Moves the turn to the next player, taking the direction and a possible
     * skip into account. A skipped player is stepped over by using step 2.
     */
    private void advanceTurn() {
        int step = skipNext ? 2 : 1;
        skipNext = false;
        currentIndex = Math.floorMod(currentIndex + direction * step, players.size());
    }

    private void printHandSizes() {
        StringBuilder line = new StringBuilder("Hand sizes: ");
        for (Player player : players) {
            line.append(player.getName()).append(" ").append(player.getHand().size()).append("   ");
        }
        System.out.println(line.toString().trim());
    }

    /**
     * @param player player whose turn it is
     * @return "Your turn" for the human, otherwise "<name>'s turn"
     */
    private String turnLabel(Player player) {
        return player instanceof HumanPlayer ? "Your turn" : player.getName() + "'s turn";
    }

    // ------------------------------------------------------------------
    // Methods used by cards to apply their effects.
    // ------------------------------------------------------------------

    /**
     * Sets the color players must match. Called by number/action cards and by
     * wild cards after the player chooses.
     *
     * @param color new game color
     */
    public void setGameColor(Color color) {
        assert color != null && color != Color.WILD : "Game color must be a real color";
        this.gameColor = color;
    }

    /**
     * Reverses the direction of play.
     */
    public void reverseDirection() {
        direction = -direction;
        System.out.println("The direction of play is reversed.");
    }

    /**
     * Marks that the next player loses their turn.
     *
     * @param skip true to skip the next player
     */
    public void setSkipNextPlayer(boolean skip) {
        this.skipNext = skip;
        if (skip) {
            System.out.println("The next player will lose their turn.");
        }
    }

    /**
     * Makes the next player draw cards (used by Draw Two and Wild Draw Four).
     * The skip flag is set separately by the card.
     *
     * @param count number of cards the next player should draw
     */
    public void drawCardsForNextPlayer(int count) {
        int nextIndex = Math.floorMod(currentIndex + direction, players.size());
        Player victim = players.get(nextIndex);

        int available = Math.min(count, deck.size());
        List<NumberCard> drawn = victim.drawCards(deck, available);

        if (available < count) {
            System.out.println(victim.getName() + " draws " + drawn.size() + " card(s), but the");
            System.out.println("deck does not have enough cards left - the game is a draw.");
            drawGame = true;
        } else {
            System.out.println(victim.getName() + " draws " + drawn.size() + " card(s).");
        }
    }

    /**
     * Asks the player who just played a wild card to choose the new color.
     *
     * @return the chosen color
     */
    public Color chooseColorForCurrentPlayer() {
        return players.get(currentIndex).chooseColor(this);
    }

    /**
     * Prints the final result: the winner, or a draw when the deck ran out.
     */
    private void printResult() {
        System.out.println();
        System.out.println("============================================================");
        if (drawGame) {
            System.out.println("The game is a draw: the deck ran out.");
        } else {
            System.out.println("GAME OVER - " + (winner instanceof HumanPlayer
                    ? "You win!"
                    : winner.getName() + " wins!"));
            for (Player player : players) {
                System.out.println("  " + player.getName() + " has " + player.getHand().size()
                        + " card(s) left.");
            }
        }
        System.out.println("============================================================");
    }
}
