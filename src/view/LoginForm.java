package view;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import util.UIStyle;

import javax.swing.*;

public class LoginForm extends JFrame {

    JTextField username = new JTextField();
    JPasswordField password = new JPasswordField();
    JButton login = new JButton("Login");

    UserDAO dao = new UserDAO();

    public LoginForm() {

        setTitle("Login");
        setSize(350, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel u = new JLabel("Username");
        JLabel p = new JLabel("Password");

        u.setBounds(40, 30, 200, 20);
        p.setBounds(40, 90, 200, 20);

        username.setBounds(40, 50, 250, 30);
        password.setBounds(40, 110, 250, 30);
        login.setBounds(40, 160, 250, 35);

        UIStyle.styleField(username);
        UIStyle.styleField(password);
        UIStyle.styleButton(login, UIStyle.PRIMARY);

        login.addActionListener(e -> loginUser());

        add(u);
        add(p);
        add(username);
        add(password);
        add(login);

        setVisible(true);
    }

    void loginUser() {

        try {

            if (username.getText().isEmpty() || password.getPassword().length == 0) {
                UIStyle.error("Enter username and password");
                return;
            }

            String hashed = PasswordUtil.hash(new String(password.getPassword()));

            User u = dao.login(username.getText(), hashed);

            if (u == null) {
                UIStyle.error("Invalid credentials");
                return;
            }

            dispose();
            new Dashboard(u);

        } catch (Exception e) {
            UIStyle.error(e.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}