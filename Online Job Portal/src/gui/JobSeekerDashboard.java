package gui;

import javax.swing.*;
import models.*;

// Job seeker dashboard to view jobs
public class JobSeekerDashboard extends JFrame {

    public JobSeekerDashboard() {
        setTitle("Job Seeker Dashboard - Available Jobs");
        setSize(500, 300);
        setLocationRelativeTo(null);

        String[] columns = {"Title", "Company", "Location"};
        String[][] data = new String[JobDatabase.jobs.size()][3];

        for (int i = 0; i < JobDatabase.jobs.size(); i++) {
            Job j = JobDatabase.jobs.get(i);
            data[i][0] = j.getTitle();
            data[i][1] = j.getCompany();
            data[i][2] = j.getLocation();
        }

        JTable table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);
        add(sp);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
