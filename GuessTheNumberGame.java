import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class GuessTheNumberGame extends JFrame implements ActionListener {
    private JTextField guessField;
    private JButton guessButton, resetButton;
    private JLabel messageLabel;
    private int randomNumber;
    private int attempts;
    public GuessTheNumberGame() {
        setTitle("🎮 Guess The Number Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1));
        getContentPane().setBackground(new Color(240, 248, 255)); 
        JLabel titleLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel);
        guessField = new JTextField();
        guessField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(guessField);
        guessButton = new JButton("Guess");
        guessButton.setFont(new Font("Arial", Font.BOLD, 16));
        guessButton.setBackground(new Color(60, 179, 113));
        guessButton.setForeground(Color.WHITE);
        guessButton.addActionListener(this);
        add(guessButton);
         messageLabel = new JLabel("Enter your guess above.", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        add(messageLabel);
        resetButton = new JButton("Play Again");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.setBackground(Color.LIGHT_GRAY);
        resetButton.addActionListener(e -> resetGame());
        resetButton.setVisible(false);
        add(resetButton);
         resetGame();
        setVisible(true);
    }
     public void resetGame() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attempts = 0;
        messageLabel.setText("Enter your guess above.");
        guessField.setText("");
        guessButton.setEnabled(true);
        resetButton.setVisible(false);
    }
     @Override
    public void actionPerformed(ActionEvent e) {
        String guessText = guessField.getText();
        try {
            int guess = Integer.parseInt(guessText);
            attempts++;
              if (guess < 1 || guess > 100) {
                messageLabel.setText("❗ Please enter a number from 1 to 100.");
            } else if (guess < randomNumber) {
                messageLabel.setText("🔼 Too low! Try again.");
            } else if (guess > randomNumber) {
                messageLabel.setText("🔽 Too high! Try again.");
            } else {
                messageLabel.setText("🎉 Correct! You guessed it in " + attempts + " tries.");
                guessButton.setEnabled(false);
                resetButton.setVisible(true);
            }

        } catch (NumberFormatException ex) {
            messageLabel.setText("❌ Invalid input. Enter a number.");
        }

        guessField.setText("");
    }
        public static void main(String[] args) {
        new GuessTheNumberGame();
    }
}
