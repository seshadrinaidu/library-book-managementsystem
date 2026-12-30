package com.msn.librarybookmanagementsystem.controller;

import com.msn.librarybookmanagementsystem.entity.BookEntity;
import com.msn.librarybookmanagementsystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// endpoint : http://localhost:8431/books
@RequestMapping("/books")
public class BookController {
    @Autowired
    BookService bookService;


    // POST : http://localhost:8431/books
    @PostMapping
    BookEntity storeBooks(@RequestBody BookEntity bookEntity){

        return bookService.createBook(bookEntity);
    }

    // GET : http://localhost:8431/books
    @GetMapping
    List<BookEntity> getAllBooks(){

        return bookService.getAllBooks();
    }


    // GET : http://localhost:8431/books/getBookById/3
    @GetMapping("/getBookById/{id}")
    BookEntity getBookById(@PathVariable("id") Long bookId){
        return bookService.getBookById(bookId);
    }

   // GET http://localhost:8431/books/category/Fiction
    @GetMapping("/category/{category}")
    List<BookEntity> getBooksByCategory(@PathVariable("category") String category){
        return bookService.getBooksByCategory(category);
    }


    // DELETE : http://localhost:8431/books/deleteBookById/4
    @DeleteMapping("/deleteBookById/{id}")
    String  deleteBookById(@PathVariable("id") Long bookId){
        bookService.deleteBookById(bookId);
        return "Book with Id"+bookId+" was Deleted Successfully";
    }

    // PUT : http://localhost:8431/books/updateBookById/4
    @PutMapping("/updateBookById/{id}")
    BookEntity updateBookById(@PathVariable("id")Long bookId,
                              @RequestBody BookEntity bookEntity){
        return bookService.updateBookById(bookEntity,bookId);
    }


}
