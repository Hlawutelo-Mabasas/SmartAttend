package view;

import dao.StudentDAO;
import model.Student;
import util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class StudentForm extends JFrame {

    JTextField number = new JTextField();
    JTextField first = new JTextField();
    JTextField last = new JTextField();
    JTextField email = new JTextField();
    JTextField course = new JTextField();

    JButton add = new JButton("Add");
    JButton update = new JButton("Update");
    JButton delete = new JButton("Delete");
    JButton refresh = new JButton("Refresh");

    JTable table = new JTable();
    DefaultTableModel model = new DefaultTableModel();

    StudentDAO dao = new StudentDAO();

    int selectedId = -1;

    public StudentForm() {

        setTitle("Student Management");
        setSize(950, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Student No");
        JLabel l2 = new JLabel("First Name");
        JLabel l3 = new JLabel("Last Name");
        JLabel l4 = new JLabel("Email");
        JLabel l5 = new JLabel("Course");

        l1.setBounds(20, 20, 120, 20);
        l2.setBounds(20, 70, 120, 20);
        l3.setBounds(20, 120, 120, 20);
        l4.setBounds(20, 170, 120, 20);
        l5.setBounds(20, 220, 120, 20);

        number.setBounds(20, 40, 200, 25);
        first.setBounds(20, 90, 200, 25);
        last.setBounds(20, 140, 200, 25);
        email.setBounds(20, 190, 200, 25);
        course.setBounds(20, 240, 200, 25);

        add.setBounds(20, 290, 100, 30);
        update.setBounds(130, 290, 100, 30);
        delete.setBounds(20, 330, 100, 30);
        refresh.setBounds(130, 330, 100, 30);

        model.setColumnIdentifiers(new String[]{
                "ID", "Student No", "First", "Last", "Email", "Course"
        });

        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(260, 20, 650, 400);

        add(l1); add(l2); add(l3); add(l4); add(l5);
        add(number); add(first); add(last); add(email); add(course);
        add(add); add(update); add(delete); add(refresh);
        add(sp);

        load();

        add.addActionListener(e -> addStudent());
        update.addActionListener(e -> updateStudent());
        delete.addActionListener(e -> deleteStudent());
        refresh.addActionListener(e -> load());

        table.getSelectionModel().addListSelectionListener(e -> fill());

        setVisible(true);
    }

    void load() {

        try {
            model.setRowCount(0);

            List<Student> list = dao.getAll();

            for (Student s : list) {
                model.addRow(new Object[]{
                        s.getStudentId(),
                        s.getStudentNumber(),
                        s.getFirstName(),
                        s.getLastName(),
                        s.getEmail(),
                        s.getCourse()
                });
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void addStudent() {

        try {

            if (number.getText().isEmpty() ||
                    first.getText().isEmpty() ||
                    last.getText().isEmpty() ||
                    email.getText().isEmpty() ||
                    course.getText().isEmpty()) {
                UIStyle.error("Fill all fields");
                return;
            }

            Student s = new Student();
            s.setStudentNumber(number.getText());
            s.setFirstName(first.getText());
            s.setLastName(last.getText());
            s.setEmail(email.getText());
            s.setCourse(course.getText());

            if (dao.add(s)) {
                UIStyle.success("Added");
                load();
                clear();
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void updateStudent() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select student");
                return;
            }

            Student s = new Student();
            s.setStudentId(selectedId);
            s.setStudentNumber(number.getText());
            s.setFirstName(first.getText());
            s.setLastName(last.getText());
            s.setEmail(email.getText());
            s.setCourse(course.getText());

            if (dao.update(s)) {
                UIStyle.success("Updated");
                load();
                clear();
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void deleteStudent() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select student");
                return;
            }

            if (dao.delete(selectedId)) {
                UIStyle.success("Deleted");
                load();
                clear();
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void fill() {

        int row = table.getSelectedRow();

        if (row != -1) {
            selectedId = (int) model.getValueAt(row, 0);
            number.setText(model.getValueAt(row, 1).toString());
            first.setText(model.getValueAt(row, 2).toString());
            last.setText(model.getValueAt(row, 3).toString());
            email.setText(model.getValueAt(row, 4).toString());
            course.setText(model.getValueAt(row, 5).toString());
        }
    }

    void clear() {

        selectedId = -1;
        number.setText("");
        first.setText("");
        last.setText("");
        email.setText("");
        course.setText("");
    }
}