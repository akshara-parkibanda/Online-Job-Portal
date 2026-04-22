package gui;

import javax.swing.*;
import models.*;

// Registration window
public class RegisterPage extends JFrame {

    public RegisterPage() {
        setTitle("Register - Online Job Portal");
        setSize(420, 320);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel u = new JLabel("Username:");
        u.setBounds(50, 50, 100, 30);
        add(u);

        JTextField userField = new JTextField();
        userField.setBounds(160, 50, 180, 30);
        add(userField);

        JLabel p = new JLabel("Password:");
        p.setBounds(50, 100, 100, 30);
        add(p);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(160, 100, 180, 30);
        add(passField);

        JLabel type = new JLabel("Account Type:");
        type.setBounds(50, 150, 100, 30);
        add(type);

        String[] roles = {"Job Seeker", "Employer"};
        JComboBox<String> roleBox = new JComboBox<>(roles);
        roleBox.setBounds(160, 150, 180, 30);
        add(roleBox);

        JButton register = new JButton("Register");
        register.setBounds(140, 210, 120, 30);
        add(register);

        register.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            String selected = (String) roleBox.getSelectedItem();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields.");
                return;
            }

            // Basic check to avoid duplicate usernames
            for (User u1 : JobDatabase.users) {
                if (u1.getUsername().equals(username)) {
                    JOptionPane.showMessageDialog(null, "Username already exists.");
                    return;
                }
            }

            if (selected.equals("Job Seeker")) {
                JobDatabase.users.add(new JobSeeker(username, password));
            } else {
                JobDatabase.users.add(new Employer(username, password));
            }

            JOptionPane.showMessageDialog(null, "Registration successful!");
            dispose();
            new MainMenu();
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
