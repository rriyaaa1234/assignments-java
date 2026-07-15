package com.library.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Book {

  @Id
  private int id;
  private String title;
  
  public int getId(){
    return  id;
  }
  public void setId(int id){
    this.id=id;
  }
  public String getTitle(){
        return title;
  }

  public void setTitle(String title){
    this.title=title;
  }
  
}
//entity -Spring,this class should become a database table.Create a BOOK table