package com.safaiet.database.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.safaiet.database.domain.entities.BookEntity;

public interface BookService {

    public BookEntity createUpdateBook(String isbn, BookEntity bookEntity);

    public List<BookEntity> findAll();

    public Page<BookEntity> findAll(Pageable pageable);

    public Optional<BookEntity> findOne(String isbn);

    public boolean isExists(String isbn);

    public BookEntity partialUpdate(String isbn, BookEntity bookEntity);

    public void delete(String isbn);
}  
  