import java.util.List;
import java.util.Random;

/**
 * A computer player. It always plays a random legal card and, after a Wild,
 * chooses the color it holds most often.
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class ComputerPlayer extends Player {

    private final Random random = new Random();

    public ComputerPlayer(String name) {
        super(name);
    }

    @Override
    public NumberCard chooseCard(List<NumberCard> legalCards, Game game) {
        return legalCards.get(random.nextInt(legalCards.size()));
    }

    @Override
    public Color chooseColor(Game game) {
        Color[] colors = Color.playableColors();
        int[] counts = new int[colors.length];

        for (NumberCard card : getHand().getCards()) {
            for (int i = 0; i < colors.length; i++) {
                if (card.getColor() == colors[i]) {
                    counts[i]++;
                }
            }
        }

        int best = 0;
        for (int i = 1; i < counts.length; i++) {
            if (counts[i] > counts[best]) {
                best = i;
            }
        }

        if (counts[best] == 0) {
            return colors[random.nextInt(colors.length)];
        }
        return colors[best];
    }
}
