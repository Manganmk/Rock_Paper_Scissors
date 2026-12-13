import javax.swing.*;

/**
 * Starts the Rock Paper Scissors game.
 */
public class RockPaperScissorsRunner
{
    /**
     * Creates the game window and shows it.
     *
     * @param args not used
     */
    public static void main(String[] args)
    {
        JFrame frame = new RockPaperScissorsFrame();
        frame.setTitle("Rock Paper Scissors Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
