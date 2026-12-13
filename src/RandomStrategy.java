import java.util.Random;

/**
 * The Random strategy picks Rock, Paper or Scissors at random, like a normal game.
 */
public class RandomStrategy implements Strategy
{
    private static final String[] MOVES = {"R", "P", "S"};
    private Random random = new Random();

    /**
     * Picks a random move. The player's move is not used.
     *
     * @param playerMove the player's move (ignored)
     * @return a random move: "R", "P" or "S"
     */
    @Override
    public String getMove(String playerMove)
    {
        return MOVES[random.nextInt(MOVES.length)];
    }
}
