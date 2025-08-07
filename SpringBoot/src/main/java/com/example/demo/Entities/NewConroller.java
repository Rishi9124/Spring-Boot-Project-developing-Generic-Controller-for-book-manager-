//package com.example.demo.Entities;
//
//import com.example.demo.Service.BookService;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//public class NewConroller {
////@RequestMapping(value = "/books" , method = RequestMethod.GET )
//@Autowired
//private BookService bookService;
//
//@GetMapping("/books")
//    public ResponseEntity<List<Book>> getBook(){
////    Book book = new Book();
////    Book book2 = new Book();
////    book.setId(1);
////    book.setTitle("internet of things");
////    book.setAuthor("darshan university");
////    book2.setId(2);
////    book2.setTitle("java ");
////    book2.setAuthor("Gtu");
//    List<Book> list = bookService.getAllBooks();
//    if(list.size()<= 0){
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//    }
//        return ResponseEntity.of(Optional.of(list))  ;
//    }
//@GetMapping("books/{id}")
//    public Book getbook(@PathVariable("id") int id){
//
//    return  this.bookService.getBookById(id);
//}
//@PostMapping("/books")
//public Book addBook(@RequestBody Book book){
//
//    //book.setId(null);
//    Book b1 = this.bookService.addbook(book);
//    System.out.println(b1);
//    return b1;
//
//}
//@DeleteMapping("/books/{id}")
// public  void deleteBook(@PathVariable("id") int id){
//    this.bookService.deleteBook(id);
//
// }
//     @PutMapping("/books/{id}")
//        public Book updateBook(@RequestBody Book book , @PathVariable("id") int id ){
//
//              this.bookService.updateBookById(book ,id);
//              return book;
//        }
//
//}
