package com.api.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.book.controller.entity.Book;
import com.api.book.controller.services.BookService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class BookController {
	
	@Autowired
	private BookService bookservice;
	
	@GetMapping("/books")
	
	public List<Book> getBooks() {	 
		return this.bookservice.getallbooks();
	}  
	
	//Get single book handler
	@GetMapping("/books/{id}")
	public Book getbook(@PathVariable("id") int id) {
		
		return bookservice.getBookById(id);
	}

	//Adding the Book handler
	@PostMapping("/books")
	public Book addBook(@RequestBody Book book) {
		//TODO: process POST request
		
		Book b = this.bookservice.addBook(book);
		
		return b;
	}
	
	//Delete book handler 
	@DeleteMapping("/books/{bookId}")
	public void deleteBook(@PathVariable("bookId") int bookId) {
		
		this.bookservice.deleteBook(bookId);
	}
	
	//Update Book Handler
	@PutMapping("/books/{BookId}")
	public Book putMethodName(@RequestBody Book book, @PathVariable("BookId") int BookId) {
		//TODO: process PUT request
		this.bookservice.updateBook(book, BookId);
		return book;
	}
}
