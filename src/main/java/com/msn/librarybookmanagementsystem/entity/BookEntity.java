package com.msn.librarybookmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "books")
@Setter
@Getter
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String bookTitle;
    private  String author;
    private String category;
    private Double price;
    private Integer publishedYear;
    private Integer availableCopies;
    
}
