package gui;

import javax.swing.*;
import java.awt.event.*;
import models.*;

// Main menu window
public class MainMenu extends JFrame implements models.PortalOperations {

    public MainMenu() {
        setTitle("Online Job Portal - Main Menu");
        setSize(350, 220);
        setLayout(null);
        setLocationRelativeTo(null); // center on screen

        JLabel titleLabel = new JLabel("Online Job Portal");
        titleLabel.setBounds(110, 10, 150, 30);
        add(titleLabel);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 60, 140, 30);
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(100, 110, 140, 30);
        add(registerBtn);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginPage();
            }
        });

        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new RegisterPage();
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // From PortalOperations interface
    @Override
    public void showMenu() {
        setVisible(true);
    }
}
