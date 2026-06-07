package view;

import dao.AttendanceDAO;
import dao.StudentDAO;
import model.Attendance;
import model.Student;
import util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;

public class AttendanceForm extends JFrame {

    JComboBox<String> students = new JComboBox<>();
    JComboBox<String> status = new JComboBox<>(new String[]{"Present", "Absent"});

    JButton mark = new JButton("Mark");
    JButton update = new JButton("Update");
    JButton delete = new JButton("Delete");
    JButton refresh = new JButton("Refresh");

    JTable table = new JTable();
    DefaultTableModel model = new DefaultTableModel();

    StudentDAO studentDAO = new StudentDAO();
    AttendanceDAO attendanceDAO = new AttendanceDAO();

    int selectedId = -1;

    public AttendanceForm() {

        setTitle("Attendance");
        setSize(900, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        students.setBounds(20, 20, 250, 30);
        status.setBounds(20, 60, 250, 30);

        mark.setBounds(20, 110, 250, 30);
        update.setBounds(20, 150, 250, 30);
        delete.setBounds(20, 190, 250, 30);
        refresh.setBounds(20, 230, 250, 30);

        model.setColumnIdentifiers(new String[]{
                "ID", "Student ID", "Date", "Status"
        });

        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300, 20, 550, 400);

        add(students);
        add(status);
        add(mark);
        add(update);
        add(delete);
        add(refresh);
        add(sp);

        loadStudents();
        loadTable();

        mark.addActionListener(e -> markAttendance());
        update.addActionListener(e -> updateAttendance());
        delete.addActionListener(e -> deleteAttendance());
        refresh.addActionListener(e -> loadTable());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                selectedId = (int) model.getValueAt(row, 0);
            }
        });

        setVisible(true);
    }

    void loadStudents() {

        try {
            students.removeAllItems();

            List<Student> list = studentDAO.getAll();

            for (Student s : list) {
                students.addItem(s.getStudentId() + " - " + s.getFirstName());
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void loadTable() {

        try {

            model.setRowCount(0);

            List<Attendance> list = attendanceDAO.getAll();

            for (Attendance a : list) {
                model.addRow(new Object[]{
                        a.getAttendanceId(),
                        a.getStudentId(),
                        a.getAttendanceDate(),
                        a.getStatus()
                });
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void markAttendance() {

        try {

            if (students.getSelectedItem() == null) {
                UIStyle.error("Select student");
                return;
            }

            String selected = students.getSelectedItem().toString();
            int studentId = Integer.parseInt(selected.split("-")[0].trim());

            String today = LocalDate.now().toString();

            if (attendanceDAO.alreadyMarked(studentId, today)) {
                UIStyle.error("Already marked today");
                return;
            }

            Attendance a = new Attendance();
            a.setStudentId(studentId);
            a.setAttendanceDate(today);
            a.setStatus(status.getSelectedItem().toString());

            if (attendanceDAO.mark(a)) {
                UIStyle.success("Marked");
                loadTable();
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void updateAttendance() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select record");
                return;
            }

            attendanceDAO.update(selectedId, status.getSelectedItem().toString());

            loadTable();

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void deleteAttendance() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select record");
                return;
            }

            attendanceDAO.delete(selectedId);

            loadTable();

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }
}