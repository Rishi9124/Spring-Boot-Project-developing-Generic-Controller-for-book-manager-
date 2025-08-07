package com.example.demo.Entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "book")
public class Book {
   @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String title;
    @OneToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    private  Aurthor author;
//
//    private Version version ;

//    @Version
//    @Column(nullable = false)
//    private int version = 0;




    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }




    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }

    public Book() {
        super();
    }

    public Aurthor getAuthor() {
        return author;
    }

    public void setAuthor(Aurthor author) {
        this.author = author;
    }

    public Book(int id, String title, Aurthor author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
}
