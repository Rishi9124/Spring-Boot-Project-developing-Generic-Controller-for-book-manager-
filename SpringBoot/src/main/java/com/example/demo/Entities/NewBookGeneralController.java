package com.example.demo.Entities;

//import com.example.demo.dao.BookRepository1;
import com.example.demo.Service.GeneralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class NewBookGeneralController extends GenralCrudController<Book , Long>{

    public NewBookGeneralController() {
        super();
    } }


