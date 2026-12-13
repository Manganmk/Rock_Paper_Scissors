import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Random;

/**
 * The game window for Rock Paper Scissors. The player clicks a button and the
 * computer picks its move using one of five strategies, chosen by chance.
 */
public class RockPaperScissorsFrame extends JFrame
{
    private JPanel mainPanel;
    private JPanel buttonPanel;
    private JPanel statsPanel;
    private JPanel resultsPanel;

    private JButton rockButton;
    private JButton paperButton;
    private JButton scissorsButton;
    private JButton quitButton;

    private JTextField playerWinsField;
    private JTextField computerWinsField;
    private JTextField tiesField;

    private JTextArea resultsArea;
    private JScrollPane scrollPane;

    private int playerWins = 0;
    private int computerWins = 0;
    private int ties = 0;

    private int playerRockCount = 0;
    private int playerPaperCount = 0;
    private int playerScissorsCount = 0;
    private String lastPlayerMove = "";

    private Random random = new Random();

    private Strategy cheat = new Cheat();
    private Strategy randomStrategy = new RandomStrategy();
    private Strategy leastUsed = new LeastUsed();
    private Strategy mostUsed = new MostUsed();
    private Strategy lastUsed = new LastUsed();

    /**
     * Builds the window: the move buttons, the stats panel and the results area.
     */
    public RockPaperScissorsFrame()
    {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.NORTH);

        createResultsPanel();
        mainPanel.add(resultsPanel, BorderLayout.CENTER);

        createStatsPanel();
        mainPanel.add(statsPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setSize(850, 700);
        setLocationRelativeTo(null);
    }

    /**
     * Makes the panel with the Rock, Paper, Scissors and Quit buttons.
     * One listener is shared by Rock, Paper and Scissors.
     */
    private void createButtonPanel()
    {
        buttonPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        buttonPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2), "Make your move"));

        rockButton = makeButton("Rock", "rock.png");
        paperButton = makeButton("Paper", "paper.png");
        scissorsButton = makeButton("Scissors", "scissors.png");
        quitButton = makeButton("Quit", "quit.png");

        rockButton.setActionCommand("R");
        paperButton.setActionCommand("P");
        scissorsButton.setActionCommand("S");

        ActionListener moveListener = (ActionEvent ae) -> playRound(ae.getActionCommand());
        rockButton.addActionListener(moveListener);
        paperButton.addActionListener(moveListener);
        scissorsButton.addActionListener(moveListener);

        quitButton.addActionListener(ae -> System.exit(0));

        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
        buttonPanel.add(quitButton);
    }

    /**
     * Makes one button with its text, and its picture if the image file is in src.
     *
     * @param text      the words on the button
     * @param imageFile the image file name in the src folder
     * @return the finished button
     */
    private JButton makeButton(String text, String imageFile)
    {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setHorizontalTextPosition(JButton.CENTER);
        button.setVerticalTextPosition(JButton.BOTTOM);

        URL imageUrl = getClass().getResource("/" + imageFile);
        if (imageUrl != null)
        {
            ImageIcon original = new ImageIcon(imageUrl);
            Image scaled = original.getImage().getScaledInstance(-1, 90, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaled));
        }
        return button;
    }

    /**
     * Makes the stats panel with read-only boxes for player wins, computer wins and ties.
     */
    private void createStatsPanel()
    {
        statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Stats"));

        playerWinsField = makeStatField();
        computerWinsField = makeStatField();
        tiesField = makeStatField();

        statsPanel.add(makeStatLabel("Player Wins:"));
        statsPanel.add(playerWinsField);
        statsPanel.add(makeStatLabel("Computer Wins:"));
        statsPanel.add(computerWinsField);
        statsPanel.add(makeStatLabel("Ties:"));
        statsPanel.add(tiesField);
    }

    /**
     * Makes one label for the stats panel.
     *
     * @param text the label text
     * @return the label
     */
    private JLabel makeStatLabel(String text)
    {
        JLabel label = new JLabel(text, JLabel.RIGHT);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        return label;
    }

    /**
     * Makes one read-only stats box that starts at 0.
     *
     * @return the text field
     */
    private JTextField makeStatField()
    {
        JTextField field = new JTextField("0", 5);
        field.setFont(new Font("SansSerif", Font.BOLD, 18));
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setEditable(false);
        return field;
    }

    /**
     * Makes the results area where every game is added as a new line.
     */
    private void createResultsPanel()
    {
        resultsPanel = new JPanel(new BorderLayout());
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Results"));

        resultsArea = new JTextArea(12, 50);
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        resultsArea.setEditable(false);
        resultsArea.setMargin(new Insets(5, 10, 5, 10));

        scrollPane = new JScrollPane(resultsArea);
        resultsPanel.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Plays one round: picks a strategy, gets the computer's move, finds the winner,
     * updates the stats and adds a line to the results.
     *
     * @param playerMove the player's move: "R", "P" or "S"
     */
    private void playRound(String playerMove)
    {
        int probability = random.nextInt(100) + 1;
        Strategy strategy;
        String strategyName;

        if (probability <= 10)
        {
            strategy = cheat;
            strategyName = "Cheat";
        }
        else if (probability <= 30)
        {
            strategy = leastUsed;
            strategyName = "Least Used";
        }
        else if (probability <= 50)
        {
            strategy = mostUsed;
            strategyName = "Most Used";
        }
        else if (probability <= 70 && !lastPlayerMove.isEmpty())
        {
            strategy = lastUsed;
            strategyName = "Last Used";
        }
        else
        {
            strategy = randomStrategy;
            strategyName = "Random";
        }

        String computerMove = strategy.getMove(playerMove);

        recordPlayerMove(playerMove);

        String result;
        if (playerMove.equals(computerMove))
        {
            ties++;
            result = moveName(playerMove) + " vs " + moveName(computerMove) + ". (Tie! Computer: " + strategyName + ")";
        }
        else if (beats(playerMove).equals(computerMove))
        {
            computerWins++;
            result = describeWin(computerMove) + ". (Computer wins! Computer: " + strategyName + ")";
        }
        else
        {
            playerWins++;
            result = describeWin(playerMove) + ". (Player wins! Computer: " + strategyName + ")";
        }

        resultsArea.append(result + "\n");
        resultsArea.setCaretPosition(resultsArea.getDocument().getLength());

        playerWinsField.setText(String.valueOf(playerWins));
        computerWinsField.setText(String.valueOf(computerWins));
        tiesField.setText(String.valueOf(ties));
    }

    /**
     * Adds the player's move to the counts and remembers it as the last move.
     * This happens after the computer picks, so the strategies only see earlier rounds.
     *
     * @param playerMove the player's move: "R", "P" or "S"
     */
    private void recordPlayerMove(String playerMove)
    {
        switch (playerMove)
        {
            case "R":
                playerRockCount++;
                break;
            case "P":
                playerPaperCount++;
                break;
            case "S":
                playerScissorsCount++;
                break;
        }
        lastPlayerMove = playerMove;
    }

    /**
     * Finds the move that beats the given move.
     *
     * @param move "R", "P" or "S"
     * @return the move that wins against it
     */
    private String beats(String move)
    {
        switch (move)
        {
            case "R":
                return "P";
            case "P":
                return "S";
            default:
                return "R";
        }
    }

    /**
     * Describes how the winning move won.
     *
     * @param winningMove the move that won: "R", "P" or "S"
     * @return a sentence such as "Rock breaks Scissors"
     */
    private String describeWin(String winningMove)
    {
        switch (winningMove)
        {
            case "R":
                return "Rock breaks Scissors";
            case "P":
                return "Paper covers Rock";
            default:
                return "Scissors cuts Paper";
        }
    }

    /**
     * Turns a one-letter move into its full name.
     *
     * @param move "R", "P" or "S"
     * @return "Rock", "Paper" or "Scissors"
     */
    private String moveName(String move)
    {
        switch (move)
        {
            case "R":
                return "Rock";
            case "P":
                return "Paper";
            default:
                return "Scissors";
        }
    }

    /**
     * Least Used: guesses the player will pick the move they have used the least,
     * so the computer picks the move that beats it. Inner class so it can see the counts.
     */
    private class LeastUsed implements Strategy
    {
        /**
         * Picks the move that beats the player's least used move.
         *
         * @param playerMove the player's move (not used, so this strategy is fair)
         * @return the computer's move
         */
        @Override
        public String getMove(String playerMove)
        {
            String least = "R";
            int leastCount = playerRockCount;

            if (playerPaperCount < leastCount)
            {
                least = "P";
                leastCount = playerPaperCount;
            }
            if (playerScissorsCount < leastCount)
            {
                least = "S";
            }
            return beats(least);
        }
    }

    /**
     * Most Used: guesses the player will pick the move they have used the most,
     * so the computer picks the move that beats it. Inner class so it can see the counts.
     */
    private class MostUsed implements Strategy
    {
        /**
         * Picks the move that beats the player's most used move.
         *
         * @param playerMove the player's move (not used, so this strategy is fair)
         * @return the computer's move
         */
        @Override
        public String getMove(String playerMove)
        {
            String most = "R";
            int mostCount = playerRockCount;

            if (playerPaperCount > mostCount)
            {
                most = "P";
                mostCount = playerPaperCount;
            }
            if (playerScissorsCount > mostCount)
            {
                most = "S";
            }
            return beats(most);
        }
    }

    /**
     * Last Used: the computer copies the move the player made last round.
     * Inner class so it can see the player's last move. Never used on the first round.
     */
    private class LastUsed implements Strategy
    {
        /**
         * Picks the same move the player used last round.
         *
         * @param playerMove the player's move (not used, so this strategy is fair)
         * @return the player's move from the last round
         */
        @Override
        public String getMove(String playerMove)
        {
            return lastPlayerMove;
        }
    }
}
