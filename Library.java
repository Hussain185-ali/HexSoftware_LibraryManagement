package com.library;
import java.util.ArrayList;
public class Library {
	ArrayList<Book>books = new ArrayList<>();
	
	void addBook(Book book) {
		books.add(book);
		System.out.println("Book added: " + book.title);
		
	}
	void issueBook(int bookId) {
		for (Book b : books) {
			if(b.bookId == bookId && !b.isIssued) {
				b.isIssued = true;
				System.out.println("Book issued: " +b.title);
				return;
				
			}
		}
		System.out.println("Book not available");
		
	}
	void returnBook(int bookId) {
		for (Book b : books) {
			if(b.bookId == bookId && b.isIssued) {
				b.isIssued = false;
				System.out.println("Book returned:" + b.title);
				return;
			}
		}
		System.out.println("Invalid book ID");
		
		}
	void showBooks() {
		for (Book b : books) {
			System.out.println(b.bookId + " - " + b.title +
			        (b.isIssued ? " (Issued)" : " (Available)"));
			
		}
	}

}
