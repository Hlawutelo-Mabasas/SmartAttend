package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAll() throws Exception {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {

                Student s = new Student();

                s.setStudentId(rs.getInt("student_id"));
                s.setStudentNumber(rs.getString("student_number"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));

                list.add(s);
            }
        }

        return list;
    }

    public boolean add(Student s) throws Exception {

        String sql = "INSERT INTO students(student_number,first_name,last_name,email,course) VALUES(?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, s.getStudentNumber());
            p.setString(2, s.getFirstName());
            p.setString(3, s.getLastName());
            p.setString(4, s.getEmail());
            p.setString(5, s.getCourse());

            return p.executeUpdate() > 0;
        }
    }

    public boolean update(Student s) throws Exception {

        String sql = "UPDATE students SET student_number=?,first_name=?,last_name=?,email=?,course=? WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, s.getStudentNumber());
            p.setString(2, s.getFirstName());
            p.setString(3, s.getLastName());
            p.setString(4, s.getEmail());
            p.setString(5, s.getCourse());
            p.setInt(6, s.getStudentId());

            return p.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);
            return p.executeUpdate() > 0;
        }
    }
}