import javax.swing.*;

public class RegisterFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public RegisterFrame() {

        setTitle("Register");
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

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(90, 150, 120, 30);
        add(registerBtn);

        registerBtn.addActionListener(e -> {

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            boolean success = User.register(user, pass);

            if(success) {

                JOptionPane.showMessageDialog(this,
                        "Registration Successful");

                dispose();

                new LoginFrame();
            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Username Exists");
            }
        });

        setVisible(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}