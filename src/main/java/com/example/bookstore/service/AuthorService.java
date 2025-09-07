package com.example.bookstore.service;

import java.util.List;

import com.example.bookstore.entity.Author;

public interface AuthorService {
Author createAuthor(Author author);
List<Author>getAllAuthor();
Author getAuthorByID(long id);
}
