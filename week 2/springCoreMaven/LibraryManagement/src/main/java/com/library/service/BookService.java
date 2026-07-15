/*package com.library.service;

import com.library.repository.BookRepository;

public class BookService {
  private BookRepository repository;
  public void setRepository(BookRepository repository){
    this.repository=repository;

  }
  public void showBook(){
    repository.displayBook();
  }
}/ */
//BookService needs BookRepository
//Can user borrow book?
//Can user return book?
//alculate fine?

package com.library.service;

import com.library.repository.BookRepository;

public class BookService {

    private BookRepository repository;

    public BookService(BookRepository repository){

        this.repository = repository;

    }

    public void showBook(){

        System.out.println("Inside Book Service");

        repository.displayBook();

    }

}
