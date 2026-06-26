package com.library.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class BookController {

  @Autowired
  private BookRepository repository;

  @GetMapping("/books")
  public List<Book> getBooks() {
    return repository.findAll();
  }
}
