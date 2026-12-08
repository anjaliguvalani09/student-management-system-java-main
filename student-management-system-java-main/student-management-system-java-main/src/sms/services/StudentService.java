package sms.services;

import sms.models.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    public static boolean addAttendance(String studentId, LocalDate date, boolean present) {
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO attendance(student_id,date,present) VALUES(?,?,?)")){
            ps.setString(1, studentId); ps.setString(2, date.toString()); ps.setInt(3, present?1:0);
            ps.executeUpdate(); return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public static boolean addAssignment(String studentId, String title, double score) {
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO assignments(student_id,title,score,date) VALUES(?,?,?,?)")){
            ps.setString(1, studentId); ps.setString(2, title); ps.setDouble(3, score); ps.setString(4, LocalDate.now().toString());
            ps.executeUpdate(); return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public static boolean addLab(String studentId, String title, double score) {
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO labs(student_id,title,score,date) VALUES(?,?,?,?)")){
            ps.setString(1, studentId); ps.setString(2, title); ps.setDouble(3, score); ps.setString(4, LocalDate.now().toString());
            ps.executeUpdate(); return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public static boolean addExam(String studentId, String title, double score) {
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO exams(student_id,title,score,date) VALUES(?,?,?,?)")){
            ps.setString(1, studentId); ps.setString(2, title); ps.setDouble(3, score); ps.setString(4, LocalDate.now().toString());
            ps.executeUpdate(); return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Retrieval methods for reports
    public static List<AttendanceRecord> getAttendance(String studentId) {
        List<AttendanceRecord> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT date,present FROM attendance WHERE student_id=? ORDER BY date")){
            ps.setString(1, studentId);
            var rs = ps.executeQuery();
            while (rs.next()){
                out.add(new AttendanceRecord(java.time.LocalDate.parse(rs.getString("date")), rs.getInt("present")==1));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return out;
    }

    public static List<Assignment> getAssignments(String studentId) {
        List<Assignment> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT title,score FROM assignments WHERE student_id=?")){
            ps.setString(1, studentId);
            var rs = ps.executeQuery();
            while (rs.next()) out.add(new Assignment(rs.getString("title"), rs.getDouble("score")));
        } catch (SQLException e) { e.printStackTrace(); }
        return out;
    }

    public static List<Lab> getLabs(String studentId) {
        List<Lab> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT title,score FROM labs WHERE student_id=?")){
            ps.setString(1, studentId);
            var rs = ps.executeQuery();
            while (rs.next()) out.add(new Lab(rs.getString("title"), rs.getDouble("score")));
        } catch (SQLException e) { e.printStackTrace(); }
        return out;
    }

    public static List<Exam> getExams(String studentId) {
        List<Exam> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT title,score FROM exams WHERE student_id=?")){
            ps.setString(1, studentId);
            var rs = ps.executeQuery();
            while (rs.next()) out.add(new Exam(rs.getString("title"), rs.getDouble("score")));
        } catch (SQLException e) { e.printStackTrace(); }
        return out;
    }

    public static List<String[]> listStudents() {
        List<String[]> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             Statement s = c.createStatement();
             var rs = s.executeQuery("SELECT id,username FROM users WHERE admin=0")){
            while (rs.next()) out.add(new String[]{rs.getString("id"), rs.getString("username")});
        } catch (SQLException e) { e.printStackTrace(); }
        return out;
    }
}
