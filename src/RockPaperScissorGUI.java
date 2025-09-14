import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RockPaperScissorGUI extends JFrame implements ActionListener {

    JButton rockButton, paperButton, scissorButton;
    JLabel computerchoice;
    JLabel computerScoreLabel, playerscorelabel, attempt;
    RockPaperScissor rockPaperScissor;
    private String playername="Player";

    //constructor
    RockPaperScissorGUI() {

        this.setTitle("Rock Paper Scissor");
        this.setSize(450, 550);
        this.setLayout(null);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        playername();
        // Initialize GUI components first
        addGuiComponents();
        playerscorelabel.setText(playername + ": 0");
        // Then pass the computerchoice label to the game logic
        rockPaperScissor = new RockPaperScissor(this, computerchoice);
    }

    private void addGuiComponents() {

        attempt = new JLabel("Attempt: 0");
        attempt.setBounds(12, 20, 450, 30);
        attempt.setFont(new Font("Dialog", Font.BOLD, 18));
        this.add(attempt);

        computerScoreLabel = new JLabel("Computer: 0");
        computerScoreLabel.setBounds(0, 43, 450, 30);
        computerScoreLabel.setFont(new Font("Dialog", Font.BOLD, 26));
        computerScoreLabel.setHorizontalAlignment(SwingUtilities.CENTER);
        this.add(computerScoreLabel);

        computerchoice = new JLabel("?");
        computerchoice.setBounds(175, 118, 98, 100);
        computerchoice.setFont(new Font("Dialog", Font.BOLD, 18));
        computerchoice.setHorizontalAlignment(SwingUtilities.CENTER);
        computerchoice.setBorder(BorderFactory.createLineBorder(Color.black));
        this.add(computerchoice);

        playerscorelabel = new JLabel("Player : 0");
        playerscorelabel.setBounds(0, 317, 450, 30);
        playerscorelabel.setFont(new Font("Dialog", Font.BOLD, 26));
        playerscorelabel.setHorizontalAlignment(SwingUtilities.CENTER);
        this.add(playerscorelabel);

        rockButton = new JButton("Rock");
        rockButton.setBounds(40, 387, 105, 81);
        rockButton.setFont(new Font("Dialog", Font.PLAIN, 18));
        rockButton.addActionListener(this);
        this.add(rockButton);

        paperButton = new JButton("Paper");
        paperButton.setBounds(160, 387, 105, 81);
        paperButton.setFont(new Font("Dialog", Font.PLAIN, 18));
        paperButton.addActionListener(this);
        this.add(paperButton);

        scissorButton = new JButton("Scissors");
        scissorButton.setBounds(280, 387, 105, 81);
        scissorButton.setFont(new Font("Dialog", Font.PLAIN, 18));
        scissorButton.addActionListener(this);
        this.add(scissorButton);
    }

    public void resetLabels() {
        attempt.setText("Attempt: 0");
        computerScoreLabel.setText("Computer: 0");
        playerscorelabel.setText(playername+": 0");
        computerchoice.setText("?");
    }

    public void playername() {
        JDialog resultDialog = new JDialog(this, "Player Name", true);
        resultDialog.setSize(300, 200);
        resultDialog.setLayout(new BorderLayout());
        resultDialog.setResizable(false);
        resultDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel inputPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel namelabel = new JLabel("Enter Your Name:");
        namelabel.setFont(new Font("Dialog", Font.BOLD, 16));
        inputPanel.add(namelabel);

        JTextField namefield = new JTextField();
        namefield.setFont(new Font("Dialog", Font.PLAIN, 16));
        inputPanel.add(namefield);

        resultDialog.add(inputPanel, BorderLayout.CENTER);

        JButton submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Dialog", Font.BOLD, 14));
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredName = namefield.getText().trim();
                if (!enteredName.isEmpty()) {
                    playername = enteredName;
                } else {
                    playername = "Player"; // Fallback name
                }

                // Optionally show greeting or update GUI with name
                JOptionPane.showMessageDialog(resultDialog, "Welcome, " + playername + "!");
                resultDialog.dispose();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submitButton);
        resultDialog.add(buttonPanel, BorderLayout.SOUTH);

        resultDialog.setLocationRelativeTo(this);
        resultDialog.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String playerchoice = e.getActionCommand();

        String result = rockPaperScissor.playRockPaperScissor(playerchoice,playername);

        computerchoice.setText(rockPaperScissor.getComputerChoice());
        attempt.setText("Attempt: " + rockPaperScissor.getAttempt());
        computerScoreLabel.setText("Computer: " + rockPaperScissor.getComputerscore());
        playerscorelabel.setText(playername + ": "+rockPaperScissor.getPlayerscore());
    }

}
