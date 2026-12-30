package com.msn.librarybookmanagementsystem.service;

import com.msn.librarybookmanagementsystem.entity.BookEntity;
import com.msn.librarybookmanagementsystem.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BooksImpl implements BookService{
    @Autowired
    BookRepo bookRepo;

    @Override
    public BookEntity createBook(BookEntity bookEntity) {
        return bookRepo.save(bookEntity);
    }

    @Override
    public List<BookEntity> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public BookEntity getBookById(Long bookId) {
        return bookRepo.findById(bookId).get();
    }

    @Override
    public List<BookEntity> getBooksByCategory(String category) {

        return bookRepo.findByCategory(category);
    }

    @Override
    public BookEntity updateBookById(BookEntity bookEntity, Long bookId) {
        BookEntity bookEntity1=getBookById(bookId);
        bookEntity1.setAuthor(bookEntity.getAuthor());
        bookEntity1.setCategory(bookEntity.getCategory());
        bookEntity1.setPrice(bookEntity.getPrice());
        bookEntity1.setPublishedYear(bookEntity.getPublishedYear());
        bookEntity1.setAvailableCopies(bookEntity.getAvailableCopies());
        return bookRepo.save(bookEntity1);
    }

    @Override
    public void deleteBookById(Long bookId) {
        bookRepo.deleteById(bookId);
    }
}
