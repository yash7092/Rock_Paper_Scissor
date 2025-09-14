import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RockPaperScissor {

    private static final String[] computerChoices = {"Rock", "Paper", "Scissors"};
    private String computerChoice;
    private int computerscore, playerscore, attempt;
    private Random random;

    // GUI reference to show dialog and update GUI from here
    private JFrame parentFrame;
    private JLabel computerChoiceLabel;

    public RockPaperScissor(JFrame parentFrame, JLabel computerChoiceLabel) {
        random = new Random();
        this.parentFrame = parentFrame;
        this.computerChoiceLabel = computerChoiceLabel;
    }

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getComputerscore() {
        return computerscore;
    }

    public int getPlayerscore() {
        return playerscore;
    }

    public int getAttempt() {
        return attempt;
    }

    public String playRockPaperScissor(String playerChoice,String playername) {
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];

        String result = "";

        if (computerChoice.equals("Rock")) {
            if (playerChoice.equals("Paper")) {
                result = "Player Wins";
                playerscore++;
            } else if (playerChoice.equals("Scissors")) {
                result = "Computer Wins";
                computerscore++;
            } else {
                result = "Draw";
            }
        } else if (computerChoice.equals("Paper")) {
            if (playerChoice.equals("Scissors")) {
                result = "Player Wins";
                playerscore++;
            } else if (playerChoice.equals("Rock")) {
                result = "Computer Wins";
                computerscore++;
            } else {
                result = "Draw";
            }
        } else if (computerChoice.equals("Scissors")) {
            if (playerChoice.equals("Rock")) {
                result = "Player Wins";
                playerscore++;
            } else if (playerChoice.equals("Paper")) {
                result = "Computer Wins";
                computerscore++;
            } else {
                result = "Draw";
            }
        }

        attempt++;  // Count this attempt

        // Show result popup AFTER showing this round's result in GUI
        if (attempt == 5) {
            // Use Swing Timer to delay the popup slightly so UI can refresh
            Timer timer = new Timer(300, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String finalResult;
                    if (playerscore > computerscore) {
                        finalResult = "🎉 You Wins the Game!";
                    } else if (computerscore > playerscore) {
                        finalResult = "💻 Computer Wins the Game!";
                    } else {
                        finalResult = "🤝 It's a Draw!";
                    }

                    showDialog("Final Scores\n"+playername+": " + playerscore +
                            "\nComputer: " + computerscore + "\n" + finalResult);
                }
            });
            timer.setRepeats(false);
            timer.start();
        }

        return result;
    }

    public void startnewgame() {
        playerscore = 0;
        computerscore = 0;
        attempt = 0;
        computerChoice = "?";
        if (computerChoiceLabel != null) {
            computerChoiceLabel.setText("?");
        }
    }

    private void showDialog(String message) {
        JDialog resultDialog = new JDialog(parentFrame, "Game Over", true);
        resultDialog.setSize(300, 200);
        resultDialog.setLayout(new BorderLayout());
        resultDialog.setResizable(false);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JTextArea resultArea = new JTextArea(message);
        resultArea.setFont(new Font("Dialog", Font.BOLD, 16));
        resultArea.setEditable(false);
        resultArea.setBackground(null);
        resultArea.setFocusable(false);
        resultArea.setOpaque(false);
        resultArea.setMargin(new Insets(15, 15, 15, 15));

        resultDialog.add(resultArea, BorderLayout.CENTER);

        JButton tryAgainButton = new JButton("Try Again");
        tryAgainButton.setFont(new Font("Dialog", Font.BOLD, 14));
        tryAgainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startnewgame(); // Reset scores & attempt

                // Reset GUI labels
                computerChoiceLabel.setText("?");
                if (parentFrame instanceof RockPaperScissorGUI gui) {
                    gui.resetLabels(); // ✅ cleanly resets the GUI
                }

                resultDialog.dispose();
            }
        });


        JPanel buttonPanel = new JPanel();
        buttonPanel.add(tryAgainButton);
        resultDialog.add(buttonPanel, BorderLayout.SOUTH);

        resultDialog.setLocationRelativeTo(parentFrame);
        resultDialog.setVisible(true);
    }
}
