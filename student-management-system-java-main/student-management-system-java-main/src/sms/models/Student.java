package sms.models;

public class Student extends User {
    public Student(String id, String username, String passwordHash){ super(id,username,passwordHash,false); }
}
