package com.example.demo.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Aurthor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int AurthorId;
    private String name;
    private String dob;
    @OneToOne
    @JsonBackReference
    private  Book book ;

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getAurthorId() {
        return AurthorId;
    }

    public void setAurthorId(int aurthorId) {
        AurthorId = aurthorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "Aurthor{" +
                "AurthorId=" + AurthorId +
                ", name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                '}';
    }

    public Aurthor() {
        super();
    }

    public Aurthor( String name, String dob) {

        this.name = name;
        this.dob = dob;
    }
}
