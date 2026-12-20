package library;

public class Member {
    private String name;
    private int id;
    private double fine;

    public Member() { this("Unknown", 0, 0.0); }

    public Member(String name, int id, double fine) {
        this.name = name;
        this.id = id;
        this.fine = 0;
        setFine(fine);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getFine() { return fine; }
    public void setFine(double fine) {
        if (Double.isFinite(fine) && fine >= 0) this.fine = fine;
    }

    public boolean canBorrow() { return fine == 0; }

    public void addFine(double amount) {
        if (Double.isFinite(amount) && amount > 0) fine += amount;
    }

    public void payFine() { fine = 0; }
}
