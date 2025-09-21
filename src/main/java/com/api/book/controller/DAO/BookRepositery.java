package com.api.book.controller.DAO;

import org.springframework.data.repository.CrudRepository;

import com.api.book.controller.entity.Book;

public interface BookRepositery extends CrudRepository<Book, Integer>{
	

	

}
