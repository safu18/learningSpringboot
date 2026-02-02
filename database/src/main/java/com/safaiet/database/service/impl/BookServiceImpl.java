package com.safaiet.database.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.domain.entities.BookEntity;
import com.safaiet.database.repositories.BookEntityRespository;
import com.safaiet.database.service.AuthorService;
import com.safaiet.database.service.BookService;

@Service
public class BookServiceImpl implements BookService {
    
    private BookEntityRespository bookEntityRespository;

    private AuthorService authorService;

    public BookServiceImpl(BookEntityRespository bookEntityRespository, 
                        AuthorService authorService) {
        this.bookEntityRespository = bookEntityRespository;
        this.authorService = authorService;
    }
     
    @Override
    public BookEntity createUpdateBook(String isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);
        return bookEntityRespository.save(bookEntity);
    }

    @Override
    public List<BookEntity> findAll() {
        List<BookEntity> list = new ArrayList<>();
        bookEntityRespository.findAll().forEach(list::add);
        return list;
    }

    @Override
    public Page<BookEntity> findAll(Pageable pageable) {
        return bookEntityRespository.findAll(pageable);
    }
    

    @Override
    public Optional<BookEntity> findOne(String isbn) {
        return bookEntityRespository.findById(isbn);
    }

    @Override
    public boolean isExists(String isbn) {
        return bookEntityRespository.existsById(isbn);
    }

    @Override
    public BookEntity partialUpdate(String isbn, BookEntity bookEntity) {
        bookEntity.setIsbn(isbn);

        return bookEntityRespository.findById(isbn).map(existingBook -> {

            AuthorEntity updatedAuthor = null;
            if (bookEntity.getAuthor() != null && 
                bookEntity.getAuthor().getId() != null) {
                updatedAuthor = bookEntity.getAuthor();
            }

            if (updatedAuthor != null && 
                    (existingBook.getAuthor() == null  
                    || existingBook.getAuthor().getId() != updatedAuthor.getId())) {
                
                authorService.findOne(updatedAuthor.getId()).ifPresent(a -> {
                    existingBook.setAuthor(AuthorEntity.builder()
                        .id(a.getId())
                        .name(a.getName())
                        .age(a.getAge())
                        .build()
                    );               
                });
            }

            Optional.ofNullable(bookEntity.getTitle())
                .ifPresent(existingBook::setTitle);

            return bookEntityRespository.save(existingBook);

        }).orElseThrow(() -> new RuntimeException("Partial Update Error: Book does not exist "));
    }

    @Override
    public void delete(String isbn) {
        bookEntityRespository.deleteById(isbn);
    }
}
