package com.safaiet.database.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import com.safaiet.database.TestDataUtil;
import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.domain.entities.BookEntity;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookRepositoryIntegrationTest {
    
    private BookEntityRespository underTest;

    @Autowired
    public BookRepositoryIntegrationTest(BookEntityRespository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testBookCanBeCreatedAndRecalled() {
        // Create author 
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();     
        BookEntity book = TestDataUtil.createTestBookEntityA(author);
        book = underTest.save(book);
        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test 
    public void testMultipleBooksCanBeCreatedAndRecalled() {
        // Create author 
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();

        BookEntity bookA = TestDataUtil.createTestBookEntityA(author);
        bookA = underTest.save(bookA);

        BookEntity bookB = TestDataUtil.createTestBookB(author);
        bookB = underTest.save(bookB);

        BookEntity bookC = TestDataUtil.createTestBookC(author);
        bookC = underTest.save(bookC);

        Iterable<BookEntity> results = underTest.findAll();
        assertThat(results)
            .hasSize(3)
            .containsExactly(bookA, bookB, bookC);
    }

    @Test
    public void testThatBookCanBeUpdated() {
        // Create author 
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();

        // Create book for author
        BookEntity book = TestDataUtil.createTestBookEntityA(author);
        underTest.save(book);
        book = underTest.findById(book.getIsbn()).get();

        // Update books title and isbn for same author
        book.setTitle("Beyond the Horizon");
        underTest.save(book);
        
        // Check update succesful
        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test 
    public void testThatBookCanBeDeleted() {
        // Create author 
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();

        // Create book for author
        BookEntity book = TestDataUtil.createTestBookEntityA(author);
        underTest.save(book);
        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();

        underTest.deleteById(book.getIsbn());
        result = underTest.findById(book.getIsbn());
        assertThat(result).isEmpty();
    } 
}
