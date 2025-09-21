package com.api.book.controller.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.book.controller.DAO.BookRepositery;
import com.api.book.controller.entity.Book;
@Service
public class BookService {
	
	@Autowired
	private BookRepositery bookrepositery;
	
	public static List<Book> list = new ArrayList<Book>();
	
	//Books
	
	/*
	 * static { list.add(new Book(12,"Java complete","Mohammed Adnan"));
	 * list.add(new Book(22,"Python complete","Mohammed Bin Salman")); list.add(new
	 * Book(33,"C# complete","Mohammed Bin Abdul Aziz")); }
	 */
	
	//get all book
	public List<Book> getallbooks(){
		
		
		return (List<Book>) this.bookrepositery.findAll();
	}
	
	//get book by id
	
	public Book getBookById(int id) {
		
		/*
		 * Book book = null; book = list.stream().filter(bk ->
		 * bk.getId()==id).findFirst().get();
		 */	
		
		
		 
		return this.bookrepositery.findById(id).orElseThrow(null);
	}
	
	//adding the book
	
	public Book addBook(Book b) {
//		list.add(b);
		 
		return bookrepositery.save(b);
	}
	
	//delete book
	
	public void deleteBook(int bid) {
		//list.removeIf(book -> book.getId() == bid);
		
		bookrepositery.deleteById(bid);
	}
	
	//Updating Book
	
	public void updateBook(Book book, int bookId) {
		/*
		 * list =list.stream().map(b ->{ if(b.getId()==bookId) {
		 * b.setTitle(book.getTitle()); b.setAuthor(book.getAuthor()); } return b;
		 * }).collect(Collectors.toList());
		 */
		book.setId(bookId);
		bookrepositery.save(book);
	}
}
