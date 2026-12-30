package com.msn.librarybookmanagementsystem.repository;

import com.msn.librarybookmanagementsystem.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<BookEntity, Long> {
    List<BookEntity> findByCategory(String category);
}
