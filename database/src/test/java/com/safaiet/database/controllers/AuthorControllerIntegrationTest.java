package com.safaiet.database.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safaiet.database.TestDataUtil;
import com.safaiet.database.domain.dto.AuthorDto;
import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.repositories.AuthorEntityRepository;


@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc 
public class AuthorControllerIntegrationTest {
    
    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    private AuthorEntityRepository authorEntityRepository;

    @Autowired
    public AuthorControllerIntegrationTest(MockMvc mockMvc, 
                                            AuthorEntityRepository authorEntityRepository) {
        this.mockMvc = mockMvc;
        this.authorEntityRepository = authorEntityRepository;
        this.objectMapper = new ObjectMapper();
    }

    @Test
    public void testThatCreateAuthorSuccessfullyReturnsHttp201Created() throws Exception {
        AuthorDto testAuthor = TestDataUtil.createTestAuthorDtoA();
        String authorJson = objectMapper.writeValueAsString(testAuthor);

        mockMvc.perform(
            MockMvcRequestBuilders.post("/authors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.status().isCreated()
        );
    }   

    @Test
    public void testThatCreateAuthorSuccessfullyReturnsSavedAuthor() throws Exception {
        AuthorDto testAuthor = TestDataUtil.createTestAuthorDtoA();
        String authorJson = objectMapper.writeValueAsString(testAuthor);

        mockMvc.perform(
            MockMvcRequestBuilders.post("/authors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").isNumber()
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(testAuthor.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(testAuthor.getAge())
        ); 
    }  
    
    @Test
    public void testThatListAuthorsSuccesfullyReturnsHttpStatus200() throws Exception {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/authors")
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }   

    @Test
    public void testThatListAuthorsSuccesfullyReturnsList() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor);        

        mockMvc.perform(
            MockMvcRequestBuilders.get("/authors")
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].id").value(testAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].name").value(testAuthor.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$[0].age").value(testAuthor.getAge())
        ); 
    }   

    @Test
    public void testThatGetAuthorReturnsHttpStatus200WhenAuthorExists() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor);    

        mockMvc.perform(
            MockMvcRequestBuilders.get("/authors/" + testAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatGetAuthorReturnsHttpStatus404WhenNoAuthorExists() throws Exception {
        Long dummyId = -1L;

        mockMvc.perform(
            MockMvcRequestBuilders.get("/authors/" + dummyId)
        ).andExpect(
            MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatGetAuthorReturnsCorrectAuthor() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor);        

        mockMvc.perform(
            MockMvcRequestBuilders.get("/authors/" + testAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(testAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(testAuthor.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(testAuthor.getAge())
        ); 
    }   

    @Test
    public void testThatFullUpdateAuthorReturnsHttpStatus200WhenAuthorExists() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor);    
        AuthorDto testAuthorDto = TestDataUtil.createTestAuthorDtoA();   
        String authorJson = objectMapper.writeValueAsString(testAuthorDto);

        mockMvc.perform(
            MockMvcRequestBuilders.put("/authors/" + testAuthor.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatFullUpdateAuthorReturnsHttpStatus404WhenNoAuthorExists() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor); 
        AuthorDto testAuthorDto = TestDataUtil.createTestAuthorDtoA();   
        String authorJson = objectMapper.writeValueAsString(testAuthorDto);

        Long dummyId = -1L;

        mockMvc.perform(
            MockMvcRequestBuilders.put("/authors/" + dummyId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatFullUpdateAuthorReturnsCorrectAuthor() throws Exception {
        AuthorEntity testAuthor = TestDataUtil.createTestAuthorEntityA();
        testAuthor = authorEntityRepository.save(testAuthor); 
        AuthorDto updatedAuthor = TestDataUtil.createTestAuthorDtoB(); 
        updatedAuthor.setId(testAuthor.getId());  
        String authorJson = objectMapper.writeValueAsString(updatedAuthor);


        mockMvc.perform(
            MockMvcRequestBuilders.put("/authors/" + testAuthor.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(updatedAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(updatedAuthor.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(updatedAuthor.getAge())
        ); 
    }   

    @Test
    public void testThatPartialUpdateAuthorReturnsHttpStatus200WhenAuthorExists() throws Exception {
        AuthorEntity savedAuthor = TestDataUtil.createTestAuthorEntityA();
        savedAuthor = authorEntityRepository.save(savedAuthor); 

        AuthorDto patchedAuthorDto = AuthorDto.builder()
                                            .name("PATCHED")
                                            .build();

        String authorJson = objectMapper.writeValueAsString(patchedAuthorDto);

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/authors/" + savedAuthor.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatPartialUpdateAuthorReturnsHttpStatus404WhenNoAuthorExists() throws Exception {
        AuthorEntity savedAuthor = TestDataUtil.createTestAuthorEntityA();
        savedAuthor = authorEntityRepository.save(savedAuthor); 

        AuthorDto patchedAuthor = TestDataUtil.createTestAuthorDtoA();   
        String authorJson = objectMapper.writeValueAsString(patchedAuthor);

        Long dummyId = -1L;

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/authors/" + dummyId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatPartialUpdateAuthorReturnsCorrectAuthor() throws Exception {
        AuthorEntity savedAuthor = TestDataUtil.createTestAuthorEntityA();
        savedAuthor = authorEntityRepository.save(savedAuthor); 

        AuthorDto patchedAuthor = AuthorDto.builder()
                                            .name("PATCHED")
                                            .build();

        String authorJson = objectMapper.writeValueAsString(patchedAuthor);

        mockMvc.perform(
            MockMvcRequestBuilders.patch("/authors/" + savedAuthor.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(authorJson)
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.id").value(savedAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.name").value(patchedAuthor.getName())
        ).andExpect(
            MockMvcResultMatchers.jsonPath("$.age").value(savedAuthor.getAge())
        ); 
    }   

    @Test
    public void testThatDeleteAuthorReturnsHttpStatus204WhenAuthorExists() throws Exception {
        AuthorEntity savedAuthor = TestDataUtil.createTestAuthorEntityA();
        savedAuthor = authorEntityRepository.save(savedAuthor); 

        mockMvc.perform(
            MockMvcRequestBuilders.delete("/authors/" + savedAuthor.getId())
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    } 

    @Test
    public void testThatDeleteAuthorReturnsHttpStatus204WhenNoAuthorExists() throws Exception {
        Long dummyId = -1L;
        
        mockMvc.perform(
            MockMvcRequestBuilders.delete("/authors/" + dummyId)
        ).andExpect(
            MockMvcResultMatchers.status().isNoContent()
        );
    } 
}
 