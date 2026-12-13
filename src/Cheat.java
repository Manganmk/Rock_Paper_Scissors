/**
 * The Cheat strategy looks at the player's move and picks the move that beats it.
 */
public class Cheat implements Strategy
{
    /**
     * Picks the move that beats the player's move.
     *
     * @param playerMove the player's move: "R", "P" or "S"
     * @return the winning move for the computer
     */
    @Override
    public String getMove(String playerMove)
    {
        String computerMove = "";
        switch (playerMove)
        {
            case "R":
                computerMove = "P";
                break;
            case "P":
                computerMove = "S";
                break;
            case "S":
                computerMove = "R";
                break;
            default:
                computerMove = "X";
                break;
        }
        return computerMove;
    }
}
