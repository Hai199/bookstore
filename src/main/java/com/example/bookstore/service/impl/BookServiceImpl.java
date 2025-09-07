package com.example.bookstore.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.bookstore.entity.Author;
import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.service.BookService;
@Service
public class BookServiceImpl implements BookService {
	private static final Logger logger=LoggerFactory.getLogger(BookServiceImpl.class);
	private final BookRepository bookRepoo;
	private final AuthorRepository authorRepository;
	public BookServiceImpl(BookRepository bookrepo,AuthorRepository authorRepository) {
		this.bookRepoo=bookrepo;
		this.authorRepository = authorRepository;
	}
	@Override
	public Book createBook(Long authorId,Book book) {

		logger.info("Creating the Book: {}",book.getTitle());
		Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        book.setAuthor(author);
		return bookRepoo.save(book);
	}

	@Override
	public Page<Book> getAllBookes(Pageable pageable) {
       logger.debug("featching all books with pageable: {}",pageable);
		return bookRepoo.findAll(pageable);
	}

	@Override
	public Book getBookById(Long id) {
		logger.debug("getting the all books by id: {}",id);
		return bookRepoo.findById(id).orElse(null);
	}

	@Override
	public Book updateBook(Long id, Book updatebook) {
		logger.info("updating the book by id:{}",id);
		return bookRepoo.findById(id).map(book  -> {
			book.setTitle(updatebook.getTitle());
			book.setPrice(updatebook.getPrice());
			book.setAuthor(updatebook.getAuthor());
			logger.debug("update the book: {}",book.getTitle());
			return bookRepoo.save(book);
		}).orElse(null);
	}

	@Override
	public void deleateBook(Long id) {
		logger.warn("deleting book by id: {}",id);
		bookRepoo.deleteById(id);
	}

	@Override
	public List<Book> getBookByAuthor(String name) {
		logger.info("Featching books by Author:{}",name);
		return bookRepoo.findByAuthorName(name);
	}

}
