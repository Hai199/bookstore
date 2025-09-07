package com.example.bookstore.service;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.bookstore.entity.Book;

public interface BookService {
Book createBook(Long authorId,Book book);
Page<Book>getAllBookes(Pageable pageable);
Book getBookById(Long id);
Book updateBook(Long id,Book book);
void deleateBook(Long id);
List<Book>getBookByAuthor(String name);
}
