import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
public class SimpleChatApp extends JFrame implements ActionListener {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
     private BufferedReader reader;
    private PrintWriter writer;
    private Socket socket;
     private boolean isServer;
     public SimpleChatApp(boolean isServer) {
        this.isServer = isServer;
        setTitle(isServer ? "Chat Server" : "Chat Client");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
         chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");
        sendButton.addActionListener(this);
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);
        add(panel, BorderLayout.SOUTH);
        setVisible(true);
        try {
            if (isServer) {
                ServerSocket serverSocket = new ServerSocket(5000);
                chatArea.append("Waiting for client to connect...\n");
                socket = serverSocket.accept();
                chatArea.append("Client connected!\n");
            } else {
                socket = new Socket("localhost", 5000);
                chatArea.append("Connected to server!\n");
            }

            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);
            new Thread(() -> {
                String msg;
                try {
                    while ((msg = reader.readLine()) != null) {
                        chatArea.append("Friend: " + msg + "\n");
                    }
                } catch (IOException e) {
                    chatArea.append("Connection closed.\n");
                }
            }).start();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error connecting: " + e.getMessage());
            System.exit(0);
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String message = inputField.getText().trim();
        if (!message.isEmpty()) {
            chatArea.append("Me: " + message + "\n");
            writer.println(message);
            inputField.setText("");
        }
    }
    public static void main(String[] args) {
        String[] options = {"Server", "Client"};
        int choice = JOptionPane.showOptionDialog(null, "Start as Server or Client?", "Choose mode",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            new SimpleChatApp(true);  // Server mode
        } else if (choice == 1) {
            new SimpleChatApp(false); // Client mode
        } else {
            System.exit(0);
        }
    }
}
