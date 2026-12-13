/**
 * A Strategy is one way for the computer to pick its move in Rock Paper Scissors.
 * Each strategy class gives its own version of getMove.
 */
public interface Strategy
{
    /**
     * Picks the computer's move.
     *
     * @param playerMove the player's move: "R", "P" or "S"
     * @return the computer's move: "R", "P" or "S"
     */
    public String getMove(String playerMove);
}
