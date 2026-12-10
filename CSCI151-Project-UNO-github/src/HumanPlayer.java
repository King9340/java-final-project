import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The human player: prints the hand, reads a choice from the keyboard, and
 * re-prompts after invalid input.
 *
 * <p>A debug switch ({@code -Duno.auto=true}) makes this player choose
 * automatically. It is only used for testing full games without typing; normal
 * runs always read from the keyboard.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class HumanPlayer extends Player {

    private final Scanner input;
    private final Random random = new Random();
    private final boolean auto = Boolean.getBoolean("uno.auto");

    public HumanPlayer(String name, Scanner input) {
        super(name);
        this.input = input;
    }

    @Override
    public NumberCard chooseCard(List<NumberCard> legalCards, Game game) {
        if (auto) {
            return legalCards.get(random.nextInt(legalCards.size()));
        }

        while (true) {
            printHand(legalCards);
            System.out.print("Choose a card (1-" + getHand().size() + "): ");
            String line = readLine();
            int choice = parseIndex(line);
            if (choice < 1 || choice > getHand().size()) {
                System.out.println("Please enter a number between 1 and " + getHand().size() + ".");
                continue;
            }
            NumberCard card = getHand().get(choice - 1);
            if (!legalCards.contains(card)) {
                System.out.println("That card is not a legal move right now. Try again.");
                continue;
            }
            return card;
        }
    }

    @Override
    public Color chooseColor(Game game) {
        if (auto) {
            Color[] colors = Color.playableColors();
            return colors[random.nextInt(colors.length)];
        }

        while (true) {
            System.out.print("Choose the new color - 1) Red  2) Green  3) Blue  4) Yellow: ");
            Color color = Color.fromInput(readLine());
            if (color != null) {
                return color;
            }
            System.out.println("Invalid color. Enter R, G, B, Y (or 1-4).");
        }
    }

    @Override
    public boolean wantsToPlayDrawnCard(NumberCard card, Game game) {
        if (auto) {
            return true;
        }
        while (true) {
            System.out.print("Play the drawn card " + card + "? (y/n): ");
            String answer = readLine().toLowerCase();
            if (answer.equals("y") || answer.equals("yes") || answer.equals("1")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no") || answer.equals("0")) {
                return false;
            }
            System.out.println("Please answer y or n.");
        }
    }

    /**
     * Prints the hand with a 1-based index; legal cards are marked with '*'.
     *
     * @param legalCards cards that may be played right now
     */
    public void printHand(List<NumberCard> legalCards) {
        System.out.println("Your hand:");
        List<NumberCard> cards = getHand().getCards();
        for (int i = 0; i < cards.size(); i++) {
            NumberCard card = cards.get(i);
            String marker = legalCards.contains(card) ? " *" : "";
            System.out.printf("  %2d) %-18s%s%n", i + 1, card, marker);
        }
    }

    /**
     * Reads one line, exiting cleanly when input is closed (for example when
     * the program is run with redirected input).
     */
    private String readLine() {
        if (!input.hasNextLine()) {
            System.out.println("\nNo more input available. Ending the game.");
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    private int parseIndex(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
}
