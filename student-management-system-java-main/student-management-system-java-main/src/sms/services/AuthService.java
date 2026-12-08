package sms.services;

import java.sql.*;
import sms.models.*;
import java.util.UUID;
import java.security.MessageDigest;

public class AuthService {
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] b = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte x : b) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (Exception e) { return Integer.toString(password.hashCode()); }
    }

    public static boolean registerStudent(String username, String password) {
        String id = UUID.randomUUID().toString();
        String hashed = hashPassword(password);
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO users(id,username,password,admin) VALUES(?,?,?,0)")){
            ps.setString(1,id); ps.setString(2,username); ps.setString(3,hashed);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public static User login(String username, String password) {
        String hashed = hashPassword(password);
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id,username,admin FROM users WHERE username=? AND password=?")){
            ps.setString(1,username); ps.setString(2,hashed);
            var rs = ps.executeQuery();
            if (rs.next()){
                String id = rs.getString("id");
                boolean admin = rs.getInt("admin")==1;
                if (admin) return new Admin(id, username, hashed);
                else return new Student(id, username, hashed);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
