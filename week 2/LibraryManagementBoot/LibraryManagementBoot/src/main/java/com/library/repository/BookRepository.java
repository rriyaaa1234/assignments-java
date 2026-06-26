package com.library.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.library.entity.Book;
public interface BookRepository extends JpaRepository<Book,Integer> {
   
  
}
//in spring framework we learnt that BookRepository was a database helper and now this springboot tells usplease create all database methods for me.we can do savbook(),updatebook() etc ourself withput jpa but with jpa spring automatically gives all these methods JpaRepository<Book,Integer> means book=table