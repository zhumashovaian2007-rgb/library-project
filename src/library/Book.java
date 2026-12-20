package library;

public class Book {
    private String title;
    private String author;
    private int pages;
    private boolean available;
    private static int count = 0;

    public Book() {
        this("Untitled", "Unknown", 1, true);
    }

    public Book(String title, String author, int pages, boolean available) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        setPages(pages);
        this.available = available;
        count++;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPages() { return pages; }
    public void setPages(int pages) {
        if (pages > 0) this.pages = pages;
        else if (this.pages <= 0) this.pages = 1;
    }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public double readingHours() {
        return pages / 40.0;
    }

    public boolean borrow() {
        if (!available) return false;
        available = false;
        return true;
    }

    public boolean returnBook() {
        if (available) return false;
        available = true;
        return true;
    }

    public static int getCount() { return count; }
}
