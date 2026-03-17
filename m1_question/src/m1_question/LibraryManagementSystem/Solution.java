package m1_question.LibraryManagementSystem;

import java.util.*;

class Book {
	private String title;
	private String author;
	private boolean available;

	public String getBookDetails() {
		return this.getTitle() + "by" + this.getAuthor() + "(Available: " + (this.isAvailable()) != null ? "true"
				: "false" + ">)";
	}

	public Book(String title, String author, boolean available) {
		this.title = title;
		this.author = author;
		this.available = available;

	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

}

interface LibraryManagement {
	void addBook(Book book);

	String borrowBook(String user, Book book) throws OutOfStockException, MaxBorrowedBooksException;

//	List<Book> getBooks();
	String viewLibraryInventory();

	public List<Book> getBooks();
}

class LibraryManagementSystem implements LibraryManagement {

	private List<Book> books=new ArrayList<Book>();
	private int maxBorrowedBooks;
	private Map<String, List<Book>> borrowedBooks=new HashMap<String, List<Book>>();

	public LibraryManagementSystem(int limit) {
		// TODO Auto-generated constructor stub
		this.maxBorrowedBooks = limit;

	}

	public void addBook(Book book) {
		books.add(book);

	}

	public String borrowBook(String user, Book book) throws OutOfStockException, MaxBorrowedBooksException {
		if (!book.isAvailable())
			throw new OutOfStockException(user);
		borrowedBooks.putIfAbsent(user, new ArrayList<Book>());
		if (borrowedBooks.get(user).size() >= maxBorrowedBooks)
			throw new MaxBorrowedBooksException(user);
		borrowedBooks.get(user).add(book);
		book.setAvailable(false);
		return "User '" + user + "' has borrowed the book '" + book.getTitle() + "'.";

	}

	public String viewLibraryInventory() {

		StringBuilder sb = new StringBuilder();

		sb.append("Library Inventory:\n");
		for (Book b : books) {
			sb.append("- ").append(b.getBookDetails()).append("\n");
		}

		sb.append("Borrowed Books:\n");

		for (String user : borrowedBooks.keySet()) {
			sb.append("User '").append(user).append("' has borrowed:\n");
			for (Book b : borrowedBooks.get(user)) {
				sb.append("- ").append(b.getBookDetails()).append("\n");
			}
		}

		return sb.toString();
	}

	public List<Book> getBooks() {
		// TODO Auto-generated method stub
		return books;
	}

}



class OutOfStockException extends RuntimeException {
	public OutOfStockException(String message) {
		// TODO Auto-generated constructor stub
		super(message);
	}
}



class MaxBorrowedBooksException extends RuntimeException {
	public MaxBorrowedBooksException(String message) {
		// TODO Auto-generated constructor stub
		super(message);
	}
}



public class Solution {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// ⭐ max borrowed limit
		int maxLimit = Integer.parseInt(sc.nextLine());

		// ⭐ number of books
		int n = Integer.parseInt(sc.nextLine());

		LibraryManagementSystem lib = new LibraryManagementSystem(maxLimit);

		// ⭐ reading books
		for (int i = 0; i < n; i++) {

			String line = sc.nextLine();
			String[] parts = line.split(",");

			String title = parts[0];
			String author = parts[1];
			boolean available = Boolean.parseBoolean(parts[2]);

			lib.addBook(new Book(title, author, available));
		}

		// ⭐ number of operations
		int q = Integer.parseInt(sc.nextLine());

		for (int i = 0; i < q; i++) {

			String opLine = sc.nextLine();
			String[] parts = opLine.split(",");

			String operation = parts[0];

			if (operation.equals("borrowBook")) {

				String user = parts[1];
				int index = Integer.parseInt(parts[2]);

				try {
					Book book = lib.getBooks().get(index - 1);
					System.out.println(lib.borrowBook(user, book));
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}

			} else if (operation.equals("viewLibrary")) {

				System.out.println(lib.viewLibraryInventory());

			}
		}

		sc.close();
	}
}
