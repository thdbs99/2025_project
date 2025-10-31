package com.example.projectsy.repository;

import com.example.projectsy.entity.Book;
import org.springframework.data.repository.CrudRepository;


public interface BookStoreRepository extends CrudRepository<Book, Long> {
}
