package dao;

import model.Attendance;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public boolean mark(Attendance a) throws Exception {

        String sql = "INSERT INTO attendance(student_id, attendance_date, status) VALUES(?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, a.getStudentId());
            p.setString(2, a.getAttendanceDate());
            p.setString(3, a.getStatus());

            return p.executeUpdate() > 0;
        }
    }

    public boolean update(int id, String status) throws Exception {

        String sql = "UPDATE attendance SET status=? WHERE attendance_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, status);
            p.setInt(2, id);

            return p.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws Exception {

        String sql = "DELETE FROM attendance WHERE attendance_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    public List<Attendance> getAll() throws Exception {

        List<Attendance> list = new ArrayList<>();

        String sql = "SELECT * FROM attendance ORDER BY attendance_date DESC";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {

                list.add(new Attendance(
                        rs.getInt("attendance_id"),
                        rs.getInt("student_id"),
                        rs.getString("attendance_date"),
                        rs.getString("status")
                ));
            }
        }

        return list;
    }

    public boolean alreadyMarked(int studentId, String date) throws Exception {

        String sql = "SELECT * FROM attendance WHERE student_id=? AND attendance_date=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, studentId);
            p.setString(2, date);

            ResultSet rs = p.executeQuery();

            return rs.next();
        }
    }
}