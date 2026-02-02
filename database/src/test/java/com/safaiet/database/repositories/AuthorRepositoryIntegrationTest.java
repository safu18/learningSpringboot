package com.safaiet.database.repositories;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;

import com.safaiet.database.TestDataUtil;
import com.safaiet.database.domain.entities.AuthorEntity;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorRepositoryIntegrationTest {

    private AuthorEntityRepository underTest;

    @Autowired
    public AuthorRepositoryIntegrationTest(AuthorEntityRepository underTest) {
        this.underTest = underTest;
    }
      
    @Test
    public void testAuthorCanBeCreatedAndRecalled() {

        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();
        underTest.save(author);
        Optional<AuthorEntity> result = underTest.findById(author.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(author);   
    }

    @Test
    public void testMultipleAuthorsCanBeCreatedAndRecalled() {

        AuthorEntity authorA = TestDataUtil.createTestAuthorEntityA();
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorC = TestDataUtil.createTestAuthorC();
        underTest.save(authorA);
        underTest.save(authorB);
        underTest.save(authorC);

        Iterable<AuthorEntity> results = underTest.findAll();
        assertThat(results)
                .hasSize(3) 
                .containsExactly(authorA, authorB, authorC);
    }

    @Test
    public void testThatAuthorCanBeUpdated() {
        
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();
        author = underTest.save(author);
    
        author.setName("Benjamin Franklin");
        author.setAge(45);
        underTest.save(author);
        
        Optional<AuthorEntity> result = underTest.findById(author.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(author);
    }

    @Test 
    public void testThatAuthorCanBeDeleted() {
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();
        underTest.save(author);
        Optional<AuthorEntity> result = underTest.findById(author.getId());
        assertThat(result).isPresent();    
        assertThat(result.get()).isEqualTo(author);     

        underTest.deleteById(author.getId());
        result = underTest.findById(author.getId());
        assertThat(result).isEmpty();
    }

    @Test
    public void testThatGetAuthorWithAgeLessThan() {
        AuthorEntity authorA = TestDataUtil.createTestAuthorEntityA();
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorC = TestDataUtil.createTestAuthorC();
        underTest.save(authorA);
        underTest.save(authorB);
        underTest.save(authorC);

        Iterable<AuthorEntity> results = underTest.ageLessThan(50);
        assertThat(results)
            .hasSize(2)
            .containsExactly(authorB, authorC);
    }

    @Test
    public void testThatGetAuthorWithAgeGreaterThan() {
        AuthorEntity authorA = TestDataUtil.createTestAuthorEntityA();
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorC = TestDataUtil.createTestAuthorC();
        underTest.save(authorA);
        underTest.save(authorB);
        underTest.save(authorC);

        Iterable<AuthorEntity> results = underTest.findAuthorWithAgeGreaterThan(50);
        assertThat(results)
            .hasSize(1)
            .containsExactly(authorA);
    }
}
 