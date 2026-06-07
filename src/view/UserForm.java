package view;

import dao.UserDAO;
import model.User;
import util.UIStyle;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class UserForm extends JFrame {

    JTextField username = new JTextField();
    JPasswordField password = new JPasswordField();
    JComboBox<String> role = new JComboBox<>(new String[]{"ADMIN", "USER"});

    JButton add = new JButton("Add");
    JButton update = new JButton("Update");
    JButton delete = new JButton("Delete");
    JButton refresh = new JButton("Refresh");

    JTable table = new JTable();
    DefaultTableModel model = new DefaultTableModel();

    UserDAO dao = new UserDAO();

    int selectedId = -1;

    public UserForm() {

        setTitle("User Management");
        setSize(850, 450);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Username");
        JLabel l2 = new JLabel("Password");
        JLabel l3 = new JLabel("Role");

        l1.setBounds(20, 20, 100, 20);
        l2.setBounds(20, 80, 100, 20);
        l3.setBounds(20, 140, 100, 20);

        username.setBounds(20, 40, 200, 30);
        password.setBounds(20, 100, 200, 30);
        role.setBounds(20, 160, 200, 30);

        add.setBounds(20, 210, 200, 30);
        update.setBounds(20, 250, 200, 30);
        delete.setBounds(20, 290, 200, 30);
        refresh.setBounds(20, 330, 200, 30);

        model.setColumnIdentifiers(new String[]{"ID", "Username", "Role"});
        table.setModel(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(260, 20, 550, 350);

        add(l1); add(l2); add(l3);
        add(username); add(password); add(role);
        add(add); add(update); add(delete); add(refresh);
        add(sp);

        load();

        add.addActionListener(e -> addUser());
        update.addActionListener(e -> updateUser());
        delete.addActionListener(e -> deleteUser());
        refresh.addActionListener(e -> load());

        table.getSelectionModel().addListSelectionListener(e -> fill());

        setVisible(true);
    }

    void load() {

        try {
            model.setRowCount(0);

            List<User> list = dao.getAll();

            for (User u : list) {
                model.addRow(new Object[]{
                        u.getId(),
                        u.getUsername(),
                        u.getRole()
                });
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void addUser() {

        try {

            if (username.getText().isEmpty() || password.getPassword().length == 0) {
                UIStyle.error("Fill all fields");
                return;
            }

            User u = new User();
            u.setUsername(username.getText());
            u.setPassword(new String(password.getPassword()));
            u.setRole(role.getSelectedItem().toString());

            if (dao.add(u)) {
                UIStyle.success("User added");
                load();
                clear();
            } else {
                UIStyle.error("Insert failed");
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void updateUser() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select user first");
                return;
            }

            User u = new User();
            u.setId(selectedId);
            u.setUsername(username.getText());
            u.setPassword(new String(password.getPassword()));
            u.setRole(role.getSelectedItem().toString());

            if (dao.update(u)) {
                UIStyle.success("Updated");
                load();
                clear();
            } else {
                UIStyle.error("Update failed");
            }

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    void deleteUser() {

        try {

            if (selectedId == -1) {
                UIStyle.error("Select user first");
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
            username.setText(model.getValueAt(row, 1).toString());
            role.setSelectedItem(model.getValueAt(row, 2).toString());
        }
    }

    void clear() {
        selectedId = -1;
        username.setText("");
        password.setText("");
    }
}