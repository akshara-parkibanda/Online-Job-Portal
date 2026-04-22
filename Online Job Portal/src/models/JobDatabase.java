package models;

import java.util.ArrayList;

// Very simple in-memory "database" using static lists
public class JobDatabase {
    public static ArrayList<Job> jobs = new ArrayList<>();
    public static ArrayList<User> users = new ArrayList<>();
}
