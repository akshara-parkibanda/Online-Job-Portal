package gui;

import javax.swing.*;
import models.*;

// Employer dashboard to post jobs
public class EmployerDashboard extends JFrame {

    public EmployerDashboard() {
        setTitle("Employer Dashboard - Post Jobs");
        setSize(420, 330);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel t = new JLabel("Job Title:");
        t.setBounds(50, 50, 100, 30);
        add(t);

        JTextField title = new JTextField();
        title.setBounds(160, 50, 180, 30);
        add(title);

        JLabel c = new JLabel("Company:");
        c.setBounds(50, 100, 100, 30);
        add(c);

        JTextField comp = new JTextField();
        comp.setBounds(160, 100, 180, 30);
        add(comp);

        JLabel l = new JLabel("Location:");
        l.setBounds(50, 150, 100, 30);
        add(l);

        JTextField loc = new JTextField();
        loc.setBounds(160, 150, 180, 30);
        add(loc);

        JButton addBtn = new JButton("Post Job");
        addBtn.setBounds(140, 210, 120, 30);
        add(addBtn);

        addBtn.addActionListener(e -> {
            String jobTitle = title.getText().trim();
            String company = comp.getText().trim();
            String location = loc.getText().trim();

            if (jobTitle.isEmpty() || company.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields.");
                return;
            }

            JobDatabase.jobs.add(new Job(jobTitle, company, location));
            JOptionPane.showMessageDialog(null, "Job posted successfully!");

            title.setText("");
            comp.setText("");
            loc.setText("");
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
