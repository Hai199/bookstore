package com.example.bookstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.entity.Author;
import com.example.bookstore.service.AuthorService;

@RestController
@RequestMapping("/api/author")
public class AuthorController {
	@Autowired
	private AuthorService authorService;
	@PostMapping
	public Author createAuthors(@RequestBody Author author) {
		return authorService.createAuthor(author);
	}
	@GetMapping
	public List<Author> getAllAuthors(){
		return authorService.getAllAuthor();
	}
	@GetMapping("/{id}")
	public Author authorById(@PathVariable Long id) {
		return authorService.getAuthorByID(id);
	}
}
