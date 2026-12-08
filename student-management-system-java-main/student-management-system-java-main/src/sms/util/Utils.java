package sms.util;
public class Utils { public static double parseDoubleSafe(String s){ try { return Double.parseDouble(s.trim()); } catch(Exception e) { return 0.0; } }
}
