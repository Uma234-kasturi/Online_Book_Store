package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bookstore.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
    // You can define custom queries here, if needed
}
