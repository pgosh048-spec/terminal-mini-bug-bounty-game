import javax.swing.*;

public class ScoreFrame extends JFrame {

    public ScoreFrame(int score, String username) {

        setTitle("Score");

        setSize(300, 250);

        setLayout(null);

        JLabel label = new JLabel(
                username + " Score: " + score);

        label.setBounds(70, 80, 200, 30);

        add(label);

        JButton exitBtn = new JButton("Exit");

        exitBtn.setBounds(90, 140, 100, 30);

        add(exitBtn);

        exitBtn.addActionListener(e -> {

            System.exit(0);
        });

        setVisible(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}