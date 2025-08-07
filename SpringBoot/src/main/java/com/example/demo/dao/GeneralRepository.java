package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;



//@Repository
@NoRepositoryBean
public interface GeneralRepository<T , ID > extends CrudRepository<T, ID> {


}
