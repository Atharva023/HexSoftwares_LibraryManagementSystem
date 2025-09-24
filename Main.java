package Library;

public class Main {
	
	public static void main(String[] args) {
		
		Library library = new Library();
		
		//Add members
		library.addMember(new Member(1, "Denver"));
		library.addMember(new Member(2, "Tokyo"));
		
		//Add books
		library.addBook(new Book(101, "Java Basics","Herbert Schidlt"));
		library.addBook(new Book(102, "Advance Java","Joshua Bloch"));
		
		//Issue and return
		library.issueBook(101, 1);
		library.issueBook(102, 2);
		library.listIssuedBooks();
		
		library.returnBook(101);
		library.listBooks();
		
	}

}
