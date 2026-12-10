import java.util.List;

/**
 * End-of-game performance report.
 *
 * <p>This class is the integration of HW1 Problem 5, which computed a GPA from
 * three parallel arrays (course titles, credit hours, grade points) with a loop
 * and printed the result to two decimal places. Here the three "courses" are
 * the card categories, the "credit hours" are category weights, and the "grade
 * points" are each category's share of the cards a player played. The GPA is
 * printed on a 4.0 scale with two decimals.</p>
 *
 * <p>CSCI 151 - Project UNO</p>
 */
public class GpaReport {

    private static final String[] CATEGORY_NAMES = {"Number", "Action", "Wild"};
    private static final int[] CATEGORY_WEIGHTS = {1, 2, 3};

    private final List<Player> players;

    public GpaReport(List<Player> players) {
        this.players = players;
    }

    /**
     * Prints one row per player: how many of each card category they played and
     * their weighted GPA.
     */
    public void print() {
        System.out.println();
        System.out.println("=== End-of-game report (HW1 Problem 5 integration) ===");
        System.out.printf("%-12s %8s %8s %8s %6s%n",
                "Player", "Number", "Action", "Wild", "GPA");

        for (Player player : players) {
            int[] counts = countByCategory(player);
            double gpa = computeGpa(counts);
            System.out.printf("%-12s %8d %8d %8d %6.2f%n",
                    player.getName(), counts[0], counts[1], counts[2], gpa);
        }

        System.out.println("GPA = weighted average (weights 1/2/3) of each category's share of");
        System.out.println("the cards played, on a 4.0 scale.");
    }

    /**
     * Counts the cards a player played, by category.
     *
     * @param player player to inspect
     * @return counts in the order Number, Action, Wild
     */
    private int[] countByCategory(Player player) {
        int[] counts = new int[CATEGORY_NAMES.length];
        for (NumberCard card : player.getPlayedCards()) {
            if (card instanceof WildCard) {
                counts[2]++;
            } else if (card instanceof ActionCard) {
                counts[1]++;
            } else {
                counts[0]++;
            }
        }
        return counts;
    }

    /**
     * Computes the weighted GPA. A player who played no card receives 0.00.
     *
     * @param counts number of cards played in each category
     * @return GPA between 0.00 and 4.00
     */
    private double computeGpa(int[] counts) {
        int total = 0;
        for (int count : counts) {
            total += count;
        }
        if (total == 0) {
            return 0.0;
        }

        // Convert each category's share into a 4.0-scale grade point, exactly
        // like the grade points in HW1 Problem 5.
        double[] gradePoints = new double[counts.length];
        for (int i = 0; i < counts.length; i++) {
            gradePoints[i] = 4.0 * counts[i] / total;
        }
        return calculateGpa(CATEGORY_WEIGHTS, gradePoints);
    }

    /**
     * The HW1 Problem 5 calculation itself: a weighted average of grade points,
     * where the weights are credit hours. Kept as a separate method so the
     * parallel-array structure of that homework is easy to see.
     *
     * @param creditHours weight of each category
     * @param gradePoints grade point (0.0-4.0) of each category
     * @return weighted GPA, or 0.0 when there are no credits
     */
    private static double calculateGpa(int[] creditHours, double[] gradePoints) {
        double totalPoints = 0.0;
        double totalCredits = 0.0;
        for (int i = 0; i < creditHours.length; i++) {
            totalPoints += creditHours[i] * gradePoints[i];
            totalCredits += creditHours[i];
        }
        if (totalCredits == 0.0) {
            return 0.0;
        }
        return totalPoints / totalCredits;
    }
}
