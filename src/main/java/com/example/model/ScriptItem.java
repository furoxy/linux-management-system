package com.example.model;

public class ScriptItem {
    private final String title;
    private final String fileName;

    public ScriptItem(String title, String fileName) {
        this.title = title;
        this.fileName = fileName;
    }

    public String getTitle() { return title; }
    public String getFileName() { return fileName; }
}