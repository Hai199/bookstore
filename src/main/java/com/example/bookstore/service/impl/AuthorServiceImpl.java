package com.example.bookstore.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.bookstore.entity.Author;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.service.AuthorService;
@Service
public class AuthorServiceImpl implements AuthorService {
private static final Logger logger=LoggerFactory.getLogger(AuthorServiceImpl.class);
private AuthorRepository authorRepo;
public AuthorServiceImpl(AuthorRepository authorRepo) {
	this.authorRepo=authorRepo;
}
	@Override
	public Author createAuthor(Author author) {
		logger.info("creating the Author:{}",author.getName());
		return authorRepo.save(author);
	}

	@Override
	public List<Author> getAllAuthor() {
		logger.info("fetching all author");
		return authorRepo.findAll();
	}

	@Override
	public Author getAuthorByID(long id) {
		logger.info("fetching Author by id:{}",id);
		return authorRepo.findById(id).orElse(null);
	}

}
