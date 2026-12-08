package sms.models;

public class Assignment {
    private String title; private double score;
    public Assignment(String title, double score){ this.title=title; this.score=score; }
    public String getTitle(){ return title; }
    public double getScore(){ return score; }
}
