package com.safaiet.database.controllers;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safaiet.database.TestDataUtil;
import com.safaiet.database.domain.dto.AuthorDto;
import com.safaiet.database.domain.dto.BookDto;
import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.domain.entities.BookEntity;
import com.safaiet.database.repositories.BookEntityRespository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;


@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class BookControllerIntegrationTest {
    
    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    private BookEntityRespository bookEntityRespository;

    @Autowired
    public BookControllerIntegrationTest(MockMvc mockMvc, 
                                    BookEntityRespository bookEntityRespository) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
        this.bookEntityRespository = bookEntityRespository;
    }

    @Test
    public void testThatCreateBookSuccessfullyReturnsHttp201Created() throws Exception {
        AuthorDto authorDto = TestDataUtil.createTestAuthorDtoA();
        BookDto testBook = TestDataUtil.createTestBookDtoA(authorDto);

        String bookJson = objectMapper.writeValueAsString(testBook);
        mockMvc.perform(
            MockMvcRequestBuilders.put("/books/" + testBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.status().isCreated()
        );
    }

    @Test
    public void testThatCreateBookSuccessfullyReturnsSavedBook() throws Exception {
        AuthorDto authorDto = TestDataUtil.createTestAuthorDtoA();
        BookDto testBook = TestDataUtil.createTestBookDtoA(authorDto);

        String bookJson = objectMapper.writeValueAsString(testBook);

        System.out.println(bookJson);

        mockMvc.perform(
            MockMvcRequestBuilders.put("/books/" + testBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(testBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(testBook.getTitle())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.name").value(authorDto.getName())
        );
    }

    @Test
    public void testThatListBooksSuccesfullyReturnsHttpStatus200() throws Exception {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/books")
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }   

    @Test
    public void testThatListBooksSuccesfullyReturnsList() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        BookEntity testBook = TestDataUtil.createTestBookEntityA(testAuthor);
        bookEntityRespository.save(testBook);        

        mockMvc.perform(
            MockMvcRequestBuilders.get("/books")
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.content[0].isbn").value(testBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.content[0].title").value(testBook.getTitle())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.content[0].author.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.content[0].author.name").value(testAuthor.getName())
        ); 
    }   

    @Test
    public void testThatGetBookReturnsHttpStatus200WhenBookExists() throws Exception {
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();
        BookEntity testBook = TestDataUtil.createTestBookEntityA(author);
        bookEntityRespository.save(testBook);

        mockMvc.perform(
            MockMvcRequestBuilders.get("/books/" + testBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatGetBookReturnsHttpStatus404WhenNoBookExists() throws Exception {
        String dummyIsbn = "dummyIsbn";

        mockMvc.perform(
            MockMvcRequestBuilders.get("/books/" + dummyIsbn)
        ).andExpect(
            MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatGetBookReturnsCorrectBook() throws Exception {
        AuthorEntity author = TestDataUtil.createTestAuthorEntityA();
        BookEntity testBook = TestDataUtil.createTestBookEntityA(author);
        testBook = bookEntityRespository.save(testBook);

        mockMvc.perform(
            MockMvcRequestBuilders.get("/books/" + testBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(testBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(testBook.getTitle())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.id").value(testBook.getAuthor().getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.name").value(author.getName())
        ); 
    }

    @Test
    public void testThatUpdateBookSuccessfullyReturnsHttp200WhenBookExists() throws Exception {
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(null);
        bookEntityRespository.save(savedBook);

        BookDto updatedBook = TestDataUtil.createTestBookDtoB(null);
        updatedBook.setIsbn(savedBook.getIsbn());
        String bookJson = objectMapper.writeValueAsString(updatedBook);

        mockMvc.perform(
            MockMvcRequestBuilders.put("/books/" + updatedBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatUpdateBookSuccessfullyReturnsCorrectBook() throws Exception {
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(null);
        bookEntityRespository.save(savedBook);

        AuthorDto authorDto = TestDataUtil.createTestAuthorDtoA();
        BookDto updatedBook = TestDataUtil.createTestBookDtoB(authorDto);
        updatedBook.setIsbn(savedBook.getIsbn());
        String bookJson = objectMapper.writeValueAsString(updatedBook);

        mockMvc.perform(
            MockMvcRequestBuilders.put("/books/" + updatedBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(updatedBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(updatedBook.getTitle())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.name").value(updatedBook.getAuthor().getName())
        ); 
    }

    @Test
    public void testThatPartialUpdateBookSuccessfullyReturnsHttp200WhenBookExists() throws Exception {
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(null);
        bookEntityRespository.save(savedBook);

        BookDto updatedBook = BookDto.builder()
                                .title("PATCHED")
                                .build();
        String bookJson = objectMapper.writeValueAsString(updatedBook);

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/books/" + savedBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatPartialUpdateBookSuccessfullyReturnsHttp404WhenNoBookExists() throws Exception {
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(null);
        bookEntityRespository.save(savedBook);

        String dummyIsbn = "dummyIsbn"; 
        BookDto updatedBook = BookDto.builder()
                                .title("PATCHED")
                                .build();
        String bookJson = objectMapper.writeValueAsString(updatedBook);

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/books/" + dummyIsbn)
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatPartialUpdateBookSuccessfullyReturnsCorrectAuthor() throws Exception {
        AuthorEntity savedAuthor = TestDataUtil.createTestAuthorEntityA();
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(savedAuthor);
        savedBook = bookEntityRespository.save(savedBook);

        BookDto updatedBook = BookDto.builder()
                                .title("PATCHED")
                                .build();
        String bookJson = objectMapper.writeValueAsString(updatedBook);

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/books/" + savedBook.getIsbn())
            .contentType(MediaType.APPLICATION_JSON)
            .content(bookJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.isbn").value(savedBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.title").value(updatedBook.getTitle())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.id").value(savedBook.getAuthor().getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.author.name").value(savedAuthor.getName())
        ); 
    }

    @Test
    public void testThatDeleteBookReturnsHttpStatus204WhenBookExists() throws Exception {
        BookEntity savedBook = TestDataUtil.createTestBookEntityA(null);
        savedBook = bookEntityRespository.save(savedBook);
        
        mockMvc.perform(
            MockMvcRequestBuilders.delete("/books/" + savedBook.getIsbn())
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    }

    @Test
    public void testThatDeleteBookReturnsHttpStatus204WhenNoBookExists() throws Exception {
        String dummyIsbn = "dummIsbn";
        
        mockMvc.perform(
            MockMvcRequestBuilders.delete("/books/" + dummyIsbn)
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    } 
}
