import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ColorfulCalculator extends JFrame implements ActionListener {
JTextField textField;
    double num1, num2, result;
    char operator;
            JButton[] numberButtons = new JButton[10];
            JButton addButton, subButton, mulButton, divButton;
            JButton decButton, equButton, delButton, clrButton;
            JPanel panel;
      Font font = new Font("Arial", Font.BOLD, 20);
     Color btnColor = new Color(60, 179, 113);  
     Color bgColor = new Color(245, 245, 245);  
     Color textColor = Color.BLACK;
     public ColorfulCalculator() {
        setTitle("Colorful Calculator");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(bgColor);
        textField = new JTextField();
        textField.setBounds(30, 25, 320, 50);
        textField.setFont(font);
        textField.setEditable(false);
        add(textField);
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("DEL");
        clrButton = new JButton("CLR");
        JButton[] funcButtons = { addButton, subButton, mulButton, divButton,
                decButton, equButton, delButton, clrButton };
        for (JButton btn : funcButtons) {
            btn.addActionListener(this);
            btn.setFont(font);
            btn.setBackground(btnColor);
            btn.setForeground(textColor);
        }for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(font);
            numberButtons[i].setBackground(btnColor);
            numberButtons[i].setForeground(textColor);
        }
        panel = new JPanel();
        panel.setBounds(30, 100, 320, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));
        panel.setBackground(bgColor);
         panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
         panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
         panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);
        add(panel);
        delButton.setBounds(30, 420, 150, 50);
        clrButton.setBounds(200, 420, 150, 50);
        add(delButton);
        add(clrButton);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textField.setText(textField.getText().concat(String.valueOf(i)));
            }
        }
        if (e.getSource() == decButton) {
            if (!textField.getText().contains(".")) {
                textField.setText(textField.getText().concat("."));
            }
        }
        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(textField.getText());
            operator = '+';
            textField.setText("");
        }
         if (e.getSource() == subButton) {
            num1 = Double.parseDouble(textField.getText());
            operator = '-';
            textField.setText("");
        }
        if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(textField.getText());
            operator = '*';
            textField.setText("");
        }
        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(textField.getText());
            operator = '/';
            textField.setText("");
        }
        if (e.getSource() == equButton) {
            num2 = Double.parseDouble(textField.getText());
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0)
                        result = num1 / num2;
                    else {
                        textField.setText("Error");
                        return;
                    }
                    break;
            }
            textField.setText(String.valueOf(result));
            num1 = result;
        }
        if (e.getSource() == clrButton) {
            textField.setText("");
        }
        if (e.getSource() == delButton) {
            String text = textField.getText();
            if (text.length() > 0) {
                textField.setText(text.substring(0, text.length() - 1));
            }
        }
    }
    public static void main(String[] args) {
        new ColorfulCalculator();
    }
}
