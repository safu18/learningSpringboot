package com.safaiet.database;

import com.safaiet.database.domain.dto.AuthorDto;
import com.safaiet.database.domain.dto.BookDto;
import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.domain.entities.BookEntity;

public final class TestDataUtil {

    private TestDataUtil() {}
    
     public static AuthorEntity createTestAuthorEntityA() {
        return AuthorEntity.builder()
                    .name("Abigail Rose")
                    .age(80) 
                    .build();
    }

    public static AuthorDto createTestAuthorDtoA() {
        return AuthorDto.builder()
                    .name("Abigail Rose")
                    .age(80) 
                    .build();
    }

    public static AuthorEntity createTestAuthorB() {
        return AuthorEntity.builder()
                    .name("Benjamin Franklin")
                    .age(45) 
                    .build();
    }

    public static AuthorDto createTestAuthorDtoB() {
        return AuthorDto.builder()
                    .name("Benjamin Franklin")
                    .age(45) 
                    .build();
    }

    public static AuthorEntity createTestAuthorC() {
        return AuthorEntity.builder()
                    .name("Cardi B")
                    .age(25) 
                    .build();
    }

    public static BookEntity createTestBookEntityA(final AuthorEntity author) {
        return BookEntity.builder()
            .isbn("978-1-2345-6789-0")
            .title("The Shadow in the Attic")
            .author(author)
            .build();
    }

    public static BookDto createTestBookDtoA(final AuthorDto author) {
        return BookDto.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(author)
                .build();
    }

    public static BookEntity createTestBookB(final AuthorEntity author) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-1")
                .title("Beyond the Horizon")
                .author(author)
                .build();
    }

    public static BookDto createTestBookDtoB(final AuthorDto author) {
        return BookDto.builder()
                .isbn("978-1-2345-6789-1")
                .title("Beyond the Horizon")
                .author(author)
                .build();
    }

    public static BookEntity createTestBookC(final AuthorEntity author) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-2")
                .title("The Last Ember")
                .author(author)
                .build();
    }
}
