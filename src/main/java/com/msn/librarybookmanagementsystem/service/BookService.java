package com.msn.librarybookmanagementsystem.service;

import com.msn.librarybookmanagementsystem.entity.BookEntity;

import java.util.List;

public interface BookService {
    BookEntity createBook(BookEntity bookEntity);
    List<BookEntity> getAllBooks();
    BookEntity getBookById(Long bookId);
    List<BookEntity> getBooksByCategory(String category);
    BookEntity updateBookById(BookEntity bookEntity,Long bookId);
    void deleteBookById(Long bookId);
}
