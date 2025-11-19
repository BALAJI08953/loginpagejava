import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;

public class LoginPage implements ActionListener {

    JFrame frame = new JFrame();

    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");

    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();

    JLabel userIDLabel = new JLabel("USER ID:");
    JLabel userPasswordLabel = new JLabel("PASSWORD:");
    JLabel messageLabel = new JLabel();

    HashMap<String, String> loginInfo = new HashMap<>();

    LoginPage(HashMap<String, String> loginInfoOriginal) {

        this.loginInfo = loginInfoOriginal;

        userIDLabel.setBounds(50, 100, 75, 25);
        userPasswordLabel.setBounds(50, 150, 75, 25);

        userIDField.setBounds(150, 100, 200, 25);
        userPasswordField.setBounds(150, 150, 200, 25);

        loginButton.setBounds(150, 200, 100, 25);
        resetButton.setBounds(260, 200, 100, 25);

        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

        messageLabel.setBounds(100, 250, 250, 35);

        frame.add(userIDLabel);
        frame.add(userPasswordLabel);
        frame.add(userIDField);
        frame.add(userPasswordField);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.add(messageLabel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton) {
            String userID = userIDField.getText();
            String password = String.valueOf(userPasswordField.getPassword());

            if (loginInfo.containsKey(userID)) {
                if (loginInfo.get(userID).equals(password)) {

                    messageLabel.setText("Login Successful!");

                    frame.dispose(); // close login page
                    new WelcomePage(userID); // open welcome page

                } else {
                    messageLabel.setText("Wrong Password");
                }
            } else {
                messageLabel.setText("User Not Found");
            }
        }

        if (e.getSource() == resetButton) {
            userIDField.setText("");
            userPasswordField.setText("");
            messageLabel.setText("");
        }
    }
}
