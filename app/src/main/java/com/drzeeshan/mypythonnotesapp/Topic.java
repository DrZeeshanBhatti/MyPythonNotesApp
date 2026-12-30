package com.drzeeshan.mypythonnotesapp;

public class Topic {
    private int id;
    private int chapterId;
    private int number;
    private String title;
    private String pdfResName; // e.g. "topic1" -> R.raw.topic1

    public Topic(int id, int chapterId, int number, String title, String pdfResName) {
        this.id = id;
        this.chapterId = chapterId;
        this.number = number;
        this.title = title;
        this.pdfResName = pdfResName;
    }
    public int getId() { return id; }
    public int getChapterId() { return chapterId; }
    public int getNumber() { return number; }
    public String getTitle() { return title; }
    public String getPdfResName() { return pdfResName; }
}
