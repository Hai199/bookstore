package com.example.bookstore.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.entity.Book;
import com.example.bookstore.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
	@Autowired
    private BookService bookService;
	@PostMapping("/author/{authorId}")
    public Book createBook(@PathVariable Long authorId, @RequestBody Book book) {
        return bookService.createBook(authorId, book);
    }
	@GetMapping
	public Page<Book> getBooks(Pageable pageable){
		return bookService.getAllBookes(pageable);
	}
	@GetMapping("/{id}")
	public Book getBook(@PathVariable Long id) {
		return bookService.getBookById(id);
	}
	@PutMapping("/{id}")
	public Book updateBooks(@PathVariable Long id,@RequestBody Book book) {
		return bookService.updateBook(id, book);
	}
	@DeleteMapping("/{id}")
	public void deleteBooks(@PathVariable Long id) {
		bookService.deleateBook(id);
	}
	@GetMapping("/by-author")
	public List<Book> bookByAuthor(@RequestParam String name){
		return bookService.getBookByAuthor(name);
	}
}
