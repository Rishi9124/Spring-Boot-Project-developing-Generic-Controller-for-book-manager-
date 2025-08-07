package com.example.demo.Entities;

//
//import com.example.demo.dao.BookRepository1;
import com.example.demo.Service.GeneralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class GenralCrudController<T , ID> {
   @Autowired
    public GeneralService generalService ;




    @GetMapping("/")
    public List<T> getAll() {
        return generalService.getAll();
    }
    @GetMapping("/{id}")
    public T getbook(@PathVariable("id") int id){
     T t =(T) this.generalService.getById(id);
        return  t;
    }
    @PostMapping("/")
    public T additem(@RequestBody T t1){

        //book.setId(null);
        T t = (T)this.generalService.save(t1);

        return t;

    }
    @DeleteMapping("/{id}")
    public  void deleteItem(@PathVariable("id") int id){
        this.generalService.delete(id);

    }
    @PutMapping("/")
    public T update(@RequestBody T t1){

        //book.setId(null);
        T t = (T)this.generalService.save(t1);

        return t;

    }
}
