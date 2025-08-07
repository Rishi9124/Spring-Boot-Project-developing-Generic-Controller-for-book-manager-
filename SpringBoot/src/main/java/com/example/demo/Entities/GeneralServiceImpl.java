package com.example.demo.Entities;

import com.example.demo.Service.GeneralService;
//import com.example.demo.dao.BookRepository1;
import com.example.demo.dao.GeneralRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

//@Service
public class GeneralServiceImpl<T, ID > implements GeneralService<T, ID> {


protected final GeneralRepository<T, ID> repository;

    public GeneralServiceImpl(GeneralRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public List<T> getAll() {
        return (List<T>) repository.findAll();
    }

    @Override
    public Optional<T> getById(ID id) {
        return repository.findById(id);
    }

    @Override
    public T save(T entity) {
        return (T) repository.save(entity);
    }

    @Override
    public void delete(ID id) {
        repository.deleteById(id);
    }

    @Override
    public T update(T t, ID id) {

      return  repository.save(t);
    }
}
