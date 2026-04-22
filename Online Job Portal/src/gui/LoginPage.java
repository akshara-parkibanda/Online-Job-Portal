package gui;

import javax.swing.*;
import models.*;

// Login screen
public class LoginPage extends JFrame {

    public LoginPage() {
        setTitle("Login - Online Job Portal");
        setSize(380, 260);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel u = new JLabel("Username:");
        u.setBounds(40, 40, 100, 30);
        add(u);

        JTextField userField = new JTextField();
        userField.setBounds(140, 40, 180, 30);
        add(userField);

        JLabel p = new JLabel("Password:");
        p.setBounds(40, 90, 100, 30);
        add(p);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(140, 90, 180, 30);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 150, 120, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String uName = userField.getText().trim();
            String pass = new String(passField.getPassword());

            if (uName.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter username and password.");
                return;
            }

            for (User u1 : JobDatabase.users) {
                if (u1.getUsername().equals(uName) &&
                        u1.getPassword().equals(pass)) {

                    JOptionPane.showMessageDialog(null, "Login successful!");

                    dispose();
                    if (u1 instanceof Employer) {
                        new EmployerDashboard();
                    } else {
                        new JobSeekerDashboard();
                    }
                    return;
                }
            }

            JOptionPane.showMessageDialog(null, "Invalid username or password.");
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
