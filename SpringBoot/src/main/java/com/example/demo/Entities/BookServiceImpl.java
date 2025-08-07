package com.example.demo.Entities;

import com.example.demo.dao.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends GeneralServiceImpl<Book, Long> {

    @Autowired
    public BookServiceImpl(BookRepository repository) {
        super(repository);
    }
}
