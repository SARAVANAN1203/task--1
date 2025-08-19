package task2;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private int bookID;
    private String title;
    private String author;
    private boolean isAvailable;
	/**
	 * @param bookID
	 * @param title
	 * @param author
	 * @param isAvailable
	 */
	public Book(int bookID, String title, String author) {
		
		this.bookID = bookID;
		this.title = title;
		this.author = author;
		this.isAvailable = true;
		
	}
	public int getBookID() {
		return bookID;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	public void displayBooks() {
		System.out.println("ID: " + bookID + " | Title: " + title + "| Author: " + author + " | Available: "  + (isAvailable? "Yes" : "No"));
		
	}
	
    
}

 class Library {
	 
	 private ArrayList<Book> books = new ArrayList<>();
	 
	 public void addBook(Book book) {
		 books.add(book);
		 
		 System.out.println("Book added successfully.");
	 }
	 
	 public void removeBook(int bookID) {
		 Book bookToRemove = searchBook(bookID);
		 
		 if(bookToRemove != null) {
			 books.remove(bookToRemove);
			 System.out.println("Book removed successfully.");
			 
		 }
		 else {
			 System.out.println("Book not found.");
	 }
	 
 }

	 public Book searchBook(int bookID) {
		 for(Book book : books) {
			 if(book.getBookID() == bookID) {
				 return book;
			 }
				 
		 }
		 return null;
		 
	 }
	 
	 public void displayBooks() {
		 if (books.isEmpty()) {
			 System.out.println("No books in the library.");
		 }
		 else {
			 System.out.println("\nLibrary Books.");
			 for(Book book : books) {
				 book.displayBooks();
			 }
		 }
	 }
 }
 

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		int choice;
		
		do {
			System.out.println("\n=== Library Menu ===");
			System.out.println("1. Add Book ");
			System.out.println("\2. Remove Book");
			System.out.println("\3. Search Book by ID");
			System.out.println("\4. Display All Books");
			System.out.println("\5.Exit");
			System.out.println("Enter choice: ");
			
			choice sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Enter Book ID: ");
				int id = sc.nextInt();
				sc.nextLine();
				
				System.out.println(" Enter Title: ");
			}
		}
	}

}
