package sms.models;

import java.util.ArrayList;
import java.util.List;

public class StudentRecord {
    private List<AttendanceRecord> attendance = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();
    private List<Lab> labs = new ArrayList<>();
    private List<Exam> exams = new ArrayList<>();

    public List<AttendanceRecord> getAttendance(){ return attendance; }
    public List<Assignment> getAssignments(){ return assignments; }
    public List<Lab> getLabs(){ return labs; }
    public List<Exam> getExams(){ return exams; }
}
