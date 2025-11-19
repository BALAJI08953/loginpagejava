import javax.swing.*;

public class WelcomePage{

    JFrame frame = new JFrame();
    JLabel welcomeLabel = new JLabel();

    WelcomePage(String userID) {

        welcomeLabel.setBounds(100, 160, 300, 40);
        welcomeLabel.setText("Welcome, " + userID + "!");

        frame.add(welcomeLabel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
