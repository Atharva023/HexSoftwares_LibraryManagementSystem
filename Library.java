package Library ;
import java.util.*;

public class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();
    private Map<Integer, Integer> issuedBooks = new HashMap<>();
    // key: bookId, value: memberId

    public void addBook(Book book) {
        books.put(book.getID(), book);
        System.out.println("Book added: " + book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member added: " + member);
    }

    public void issueBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            System.out.println("Book or Member not found.");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book already issued.");
            return;
        }

        book.setIssued(true);
        issuedBooks.put(bookId, memberId);
        System.out.println("Book \"" + book.getTitle() +
                "\" issued to " + member.getName());
    }

    public void returnBook(int bookId) {
        Book book = books.get(bookId);
        if (book == null || !book.isIssued()) {
            System.out.println("Book not issued or not found.");
            return;
        }

        book.setIssued(false);
        int memberId = issuedBooks.remove(bookId);
        System.out.println("Book \"" + book.getTitle() +
                "\" returned by " + members.get(memberId).getName());
    }

    public void listBooks() {
        System.out.println("\n--- All Books ---");
        for (Book b : books.values()) System.out.println(b);
    }

    public void listIssuedBooks() {
        System.out.println("\n--- Issued Books ---");
        for (Map.Entry<Integer, Integer> entry : issuedBooks.entrySet()) {
            Book b = books.get(entry.getKey());
            Member m = members.get(entry.getValue());
            System.out.println(b.getTitle() + " -> " + m.getName());
        }
    }
}
