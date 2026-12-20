package library;

public class Loan {
    private String bookTitle;
    private String memberName;
    private int days;
    private boolean returned;

    public Loan() { this("Untitled", "Unknown", 14, false); }

    public Loan(String bookTitle, String memberName, int days, boolean returned) {
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.days = 14;
        setDays(days);
        this.returned = returned;
    }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public int getDays() { return days; }
    public void setDays(int days) { if (days > 0) this.days = days; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public double lateFee(int actualDays) {
        return Math.max(0, actualDays - days) * 0.50;
    }

    public boolean extend(int extraDays) {
        if (returned || extraDays <= 0) return false;
        days += extraDays;
        return true;
    }

    public void close() { returned = true; }
}
