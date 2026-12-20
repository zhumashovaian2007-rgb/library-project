package library;

import java.util.Scanner;

public class Main {
    private static void showBook(Book book) {
        System.out.printf("%s by %s, %d pages, available=%s%n",
                book.getTitle(), book.getAuthor(), book.getPages(), book.isAvailable());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book inputBook = new Book();
        System.out.print("Enter book title: ");
        inputBook.setTitle(scanner.nextLine());
        System.out.print("Enter author: ");
        inputBook.setAuthor(scanner.nextLine());
        System.out.print("Enter number of pages: ");
        try {
            inputBook.setPages(Integer.parseInt(scanner.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Keeping the default page count.");
        }
        System.out.println("Before modification:");
        showBook(inputBook);
        inputBook.setTitle(inputBook.getTitle() + " (library copy)");
        System.out.println("After modification:");
        showBook(inputBook);
        System.out.printf("Estimated reading time: %.2f hours%n", inputBook.readingHours());
        System.out.println("Borrow successful: " + inputBook.borrow());
        System.out.println("Return successful: " + inputBook.returnBook());

        Member member = new Member("Alex", 101, 0);
        System.out.println("Member: " + member.getName() + ", ID: " + member.getId());
        member.addFine(3.5);
        System.out.println("Fine: " + member.getFine() + ", can borrow: " + member.canBorrow());
        member.payFine();
        System.out.println("After payment, can borrow: " + member.canBorrow());

        Loan loan = new Loan(inputBook.getTitle(), member.getName(), 14, false);
        System.out.println("Loan: " + loan.getBookTitle() + " for " + loan.getMemberName());
        System.out.println("Extended: " + loan.extend(3) + ", days: " + loan.getDays());
        System.out.printf("Late fee after 20 days: %.2f%n", loan.lateFee(20));
        loan.close();
        System.out.println("Returned: " + loan.isReturned());

        Book[] books = {inputBook, new Book("Dune", "Frank Herbert", 412, true),
                new Book("1984", "George Orwell", 328, true)};
        System.out.println("Library books:");
        for (Book book : books) showBook(book);
        System.out.println("Total books created: " + Book.getCount());
        scanner.close();
    }
}
