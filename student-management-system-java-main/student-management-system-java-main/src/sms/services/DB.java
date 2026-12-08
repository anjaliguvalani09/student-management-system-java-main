package sms.services;

import java.sql.*;
import java.nio.file.*;

public class DB {
    private static final String DB_FILE = "data/sms.db";
    private static final String URL = "jdbc:sqlite:" + DB_FILE;

    public static void init() {
        try {
            Files.createDirectories(Paths.get("data"));
            try (Connection c = getConnection()) {
                try (Statement s = c.createStatement()) {
                    // users table
                    s.execute("CREATE TABLE IF NOT EXISTS users (id TEXT PRIMARY KEY, username TEXT UNIQUE, password TEXT, admin INTEGER)");
                    // attendance
                    s.execute("CREATE TABLE IF NOT EXISTS attendance (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id TEXT, date TEXT, present INTEGER)");
                    // assignments
                    s.execute("CREATE TABLE IF NOT EXISTS assignments (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id TEXT, title TEXT, score REAL, date TEXT)");
                    // labs
                    s.execute("CREATE TABLE IF NOT EXISTS labs (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id TEXT, title TEXT, score REAL, date TEXT)");
                    // exams
                    s.execute("CREATE TABLE IF NOT EXISTS exams (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id TEXT, title TEXT, score REAL, date TEXT)");
                }
                // Ensure default admin exists
                try (PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM users WHERE admin=1")){
                    var rs = ps.executeQuery();
                    if (rs.next() && rs.getInt(1)==0) {
                        try (PreparedStatement ins = c.prepareStatement("INSERT INTO users(id,username,password,admin) VALUES(?,?,?,1)")){
                            String id = java.util.UUID.randomUUID().toString();
                            ins.setString(1,id);
                            ins.setString(2,"admin");
                            ins.setString(3, AuthService.hashPassword("admin"));
                            ins.executeUpdate();
                            System.out.println("Default admin created -> username: admin password: admin");
                        }
                    }
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}