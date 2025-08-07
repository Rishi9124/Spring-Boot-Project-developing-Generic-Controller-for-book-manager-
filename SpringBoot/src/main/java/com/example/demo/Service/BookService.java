//package com.example.demo.Service;
//
//import com.example.demo.Entities.Book;
//import com.example.demo.dao.com.example.demo.dao.BookRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class BookService {
//
//   public static List<Book> list = new ArrayList<>();
//
////    static {
////        list.add(new Book(11 , "javaprograming" , "java devloper"));
////        list.add(new Book(12 , "java Spring Core" , "java Spring devloper"));
////        list.add(new Book(13 , "java Spring boot" , "java Spring Boot devloper"));
////    }
//@Autowired
//    private com.example.demo.dao.BookRepository  bookRepository;
//
//    public List<Book> getAllBooks(){
//        List<Book> list = (List<Book>)this.bookRepository.findAll();
//
//        return list;
//    }
//    public  Book getBookById(int id){
//        Book book = new Book();
//        try{ book = this.bookRepository.findById(id);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//      //  book = list.stream().filter(e -> e.getId() == id).findFirst().get();
//        return  book ;
//    }
//    public Book addbook(Book b){
//     Book result = this.bookRepository.save(b);
//        return result ;
//    }
//    public void deleteBook(int id){
//          bookRepository.deleteById(id);
//
//    }
//
//   public void updateBookById(Book book , int id){
//////        list = list.stream().map(b->{
//////             if(b.getId() == id){
//////                 b.setTitle(book.getTitle());
//////                 b.setAuthor(book.getAuthor());
//////             }
//          book.setId(id);
//             bookRepository.save(book);
//   }
//}
