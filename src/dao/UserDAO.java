package dao;

import model.User;
import util.DBConnection;
import util.PasswordUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public User login(String username, String password) throws Exception {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, username);
            p.setString(2, password);

            ResultSet rs = p.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                );
            }
        }

        return null;
    }

    public boolean add(User u) throws Exception {

        String sql = "INSERT INTO users(username, password, role) VALUES(?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, u.getUsername());
            p.setString(2, PasswordUtil.hash(u.getPassword()));
            p.setString(3, u.getRole());

            return p.executeUpdate() > 0;
        }
    }

    public boolean update(User u) throws Exception {

        String sql = "UPDATE users SET username=?, password=?, role=? WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, u.getUsername());
            p.setString(2, PasswordUtil.hash(u.getPassword()));
            p.setString(3, u.getRole());
            p.setInt(4, u.getId());

            return p.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {

        String sql = "DELETE FROM users WHERE id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);
            return p.executeUpdate() > 0;
        }
    }

    public List<User> getAll() throws Exception {

        List<User> list = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {

                list.add(new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                ));
            }
        }

        return list;
    }
}