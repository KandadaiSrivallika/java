package com.plagiarism;

public class Document {
    private String fileName;
    private String content;
    private double plagiarismPercentage;

    public Document(String fileName, String content, double plagiarismPercentage) {
        this.fileName = fileName;
        this.content = content;
        this.plagiarismPercentage = plagiarismPercentage;
    }

    public String getFileName() {
        return fileName;
    }

    public String getContent() {
        return content;
    }

    public double getPlagiarismPercentage() {
        return plagiarismPercentage;
    }

    @Override
    public String toString() {
        return "File: " + fileName +
                " | Similarity: " + plagiarismPercentage + "%";
    }
}