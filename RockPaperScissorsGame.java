//package calculatorUGI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class RockPaperScissorsGame extends JFrame implements ActionListener {
     private JButton rockButton, paperButton, scissorsButton;
    private JLabel resultLabel, computerChoiceLabel, playerChoiceLabel;
    private Random random;
      public RockPaperScissorsGame() {
        setTitle("Rock Paper Scissors");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1));
          JLabel titleLabel = new JLabel("Rock, Paper, Scissors Game", SwingConstants.CENTER);
         titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel);
         playerChoiceLabel = new JLabel("Your choice: ", SwingConstants.CENTER);
        add(playerChoiceLabel);
          computerChoiceLabel = new JLabel("Computer choice: ", SwingConstants.CENTER);
        add(computerChoiceLabel);
          JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout()); 
        rockButton = new JButton("Rock");
        paperButton = new JButton("Paper");
        scissorsButton = new JButton("Scissors");
         rockButton.addActionListener(this);
        paperButton.addActionListener(this);
        scissorsButton.addActionListener(this);
         buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
         add(buttonPanel);
          resultLabel = new JLabel("Make your move!", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(resultLabel);
         random = new Random();
         setVisible(true);
    }
     @Override
    public void actionPerformed(ActionEvent e) {
        String playerChoice = "";
        if (e.getSource() == rockButton) {
            playerChoice = "Rock";
        } else if (e.getSource() == paperButton) {
            playerChoice = "Paper";
        } else if (e.getSource() == scissorsButton) {
            playerChoice = "Scissors";
        }
         playerChoiceLabel.setText("Your choice: " + playerChoice);
          String[] choices = {"Rock", "Paper", "Scissors"};
        String computerChoice = choices[random.nextInt(3)];
        computerChoiceLabel.setText("Computer choice: " + computerChoice);
           String result = determineWinner(playerChoice, computerChoice);
        resultLabel.setText(result);
    }
     private String determineWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "It's a tie!";
        }
        switch (player) {
            case "Rock":
                return (computer.equals("Scissors")) ? "You win!" : "You lose!";
            case "Paper":
                return (computer.equals("Rock")) ? "You win!" : "You lose!";
            case "Scissors":
                return (computer.equals("Paper")) ? "You win!" : "You lose!";
            default:
                return "Error!";
        }
    }
     public static void main(String[] args) {
        new RockPaperScissorsGame();
    }
}


    
