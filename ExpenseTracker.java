import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
public class ExpenseTracker extends JFrame {
    private JTextField descField, amountField, dateField;
    private JTextArea expenseArea;
    private JLabel totalLabel;
    private ArrayList<String> expenses = new ArrayList<>();
    private double total = 0.0;
    public ExpenseTracker() {
        setTitle("Expense Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("Description:"));
        descField = new JTextField();
        inputPanel.add(descField);
        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);
         inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        inputPanel.add(dateField);
         JButton addButton = new JButton("Add Expense");
        inputPanel.add(addButton);
        JButton saveButton = new JButton("Save Expenses");
        inputPanel.add(saveButton);
        add(inputPanel, BorderLayout.NORTH);
        expenseArea = new JTextArea();
        expenseArea.setEditable(false);
        add(new JScrollPane(expenseArea), BorderLayout.CENTER);
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(totalLabel, BorderLayout.SOUTH);
        addButton.addActionListener(e -> {
            String desc = descField.getText().trim();
            String amountStr = amountField.getText().trim();
            String date = dateField.getText().trim();
            if(desc.isEmpty() || amountStr.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }
            try {
                double amount = Double.parseDouble(amountStr);
                String expenseEntry = String.format("%s - $%.2f on %s", desc, amount, date);
                expenses.add(expenseEntry);
                total += amount;
                updateExpenseArea();
                descField.setText("");
                amountField.setText("");
                dateField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
            }
        });
        saveButton.addActionListener(e -> saveExpenses());

        setVisible(true);
    }

    private void updateExpenseArea() {
        expenseArea.setText("");
        for(String exp : expenses) {
            expenseArea.append(exp + "\n");
        }
        totalLabel.setText(String.format("Total: $%.2f", total));
    }
     private void saveExpenses() {
        JFileChooser fileChooser = new JFileChooser();
        if(fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try(PrintWriter pw = new PrintWriter(file)) {
                for(String exp : expenses) {
                    pw.println(exp);
                }
                pw.println("Total: $" + String.format("%.2f", total));
                JOptionPane.showMessageDialog(this, "Expenses saved successfully.");
            } catch(IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving file.");
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ExpenseTracker::new);
    }
}

