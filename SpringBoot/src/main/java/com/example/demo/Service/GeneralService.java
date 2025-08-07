package com.example.demo.Service;

import com.example.demo.Entities.Book;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public interface GeneralService<T, ID> {
    List<T> getAll();

    Optional<T> getById(ID id);

    T save(T entity);

    void delete(ID id);

   T update(T t , ID id);
}


