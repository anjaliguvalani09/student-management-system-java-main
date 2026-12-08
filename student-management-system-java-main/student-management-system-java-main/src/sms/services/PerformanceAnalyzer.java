package sms.services;

import sms.models.*;
import java.util.List;
import java.util.stream.Collectors;

public class PerformanceAnalyzer {
    public static String generateReport(String studentId) {
        var rec = new StudentRecord();
        var att = StudentService.getAttendance(studentId);
        rec.getAttendance().addAll(att);
        rec.getAssignments().addAll(StudentService.getAssignments(studentId));
        rec.getLabs().addAll(StudentService.getLabs(studentId));
        rec.getExams().addAll(StudentService.getExams(studentId));

        StringBuilder sb = new StringBuilder();
        long totalDays = rec.getAttendance().size();
        long present = rec.getAttendance().stream().filter(AttendanceRecord::isPresent).count();
        double attendancePct = totalDays==0?0: (present*100.0)/totalDays;
        sb.append(String.format("Attendance: %d/%d (%.2f%%)\n", present, totalDays, attendancePct));

        double avgAssign = rec.getAssignments().stream().mapToDouble(Assignment::getScore).average().orElse(0);
        double avgLab = rec.getLabs().stream().mapToDouble(Lab::getScore).average().orElse(0);
        double avgExam = rec.getExams().stream().mapToDouble(Exam::getScore).average().orElse(0);
        sb.append(String.format("Assignments Avg: %.2f\nLabs Avg: %.2f\nExams Avg: %.2f\n", avgAssign, avgLab, avgExam));

        double overall = avgAssign * 0.3 + avgLab * 0.2 + avgExam * 0.5;
        sb.append(String.format("Overall (weights A:30%% L:20%% E:50%%): %.2f\n", overall));

        if (overall >= 85) sb.append("Performance: Excellent\n");
        else if (overall >= 70) sb.append("Performance: Good - keep improving\n");
        else if (overall >= 50) sb.append("Performance: Average - needs attention\n");
        else sb.append("Performance: Poor - plan corrective actions\n");

        if (!rec.getExams().isEmpty()) {
            double last = rec.getExams().get(rec.getExams().size()-1).getScore();
            sb.append(String.format("Last exam: %.2f compared to exam avg %.2f\n", last, avgExam));
        }
        return sb.toString();
    }
}
