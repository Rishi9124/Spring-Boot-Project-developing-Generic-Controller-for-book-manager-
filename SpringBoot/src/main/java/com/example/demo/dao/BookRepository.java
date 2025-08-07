package com.example.demo.dao;

import com.example.demo.Entities.Book;
import com.example.demo.dao.GeneralRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
@Repository
@Primary

public interface BookRepository extends GeneralRepository<Book, Long> {
}

