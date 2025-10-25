package org.bible.dtos;

public class BibleVerseRequest {
    private String filePath;
    private String bookName;
    private int chapter;
    private int verse;

    public BibleVerseRequest(String filePath, String bookName, int chapter, int verse) {
        this.filePath = filePath;
        this.bookName = bookName;
        this.chapter = chapter;
        this.verse = verse;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getChapter() {
        return chapter;
    }

    public void setChapter(int chapter) {
        this.chapter = chapter;
    }

    public int getVerse() {
        return verse;
    }

    public void setVerse(int verse) {
        this.verse = verse;
    }
}
