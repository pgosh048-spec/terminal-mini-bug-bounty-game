import javax.swing.*;

public class LoginFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {

        setTitle("Login");
        setSize(300, 250);
        setLayout(null);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(30, 40, 100, 25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(120, 40, 120, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(30, 90, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(120, 90, 120, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(30, 150, 90, 30);
        add(loginBtn);

        JButton regBtn = new JButton("Register");
        regBtn.setBounds(140, 150, 100, 30);
        add(regBtn);

        loginBtn.addActionListener(e -> {

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            if(User.login(user, pass)) {

                dispose();

                new GameFrame(user);
            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Login");
            }
        });

        regBtn.addActionListener(e -> {

            dispose();

            new RegisterFrame();
        });

        setVisible(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}