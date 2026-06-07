package view;

import model.User;
import util.UIStyle;

import javax.swing.*;

public class Dashboard extends JFrame {

    User user;

    public Dashboard(User user) {

        this.user = user;

        setTitle("Dashboard - " + user.getRole());
        setSize(900, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JButton students = new JButton("Students");
        JButton attendance = new JButton("Attendance");
        JButton users = new JButton("Users");

        UIStyle.styleButton(students, UIStyle.PRIMARY);
        UIStyle.styleButton(attendance, UIStyle.PRIMARY);
        UIStyle.styleButton(users, UIStyle.ERROR);

        students.setBounds(20, 100, 160, 40);
        attendance.setBounds(20, 160, 160, 40);
        users.setBounds(20, 220, 160, 40);

        add(students);
        add(attendance);

        if (user.getRole().equals("ADMIN")) {
            add(users);
        }

        students.addActionListener(e -> new StudentForm());
        attendance.addActionListener(e -> new AttendanceForm());

        setVisible(true);
    }
}