package com.safaiet.database.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.safaiet.database.domain.entities.AuthorEntity;
import com.safaiet.database.repositories.AuthorEntityRepository;
import com.safaiet.database.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

    private AuthorEntityRepository authorEntityRepository;

    public AuthorServiceImpl(AuthorEntityRepository authorEntityRepository) {
        this.authorEntityRepository = authorEntityRepository;
    }

    @Override
    public AuthorEntity save(AuthorEntity authorEntity) {
        return save(authorEntity.getId(), authorEntity);
    }

    @Override
    public AuthorEntity save(Long id, AuthorEntity authorEntity) {
        authorEntity.setId(id);
        return authorEntityRepository.save(authorEntity);
    }

    @Override
    public List<AuthorEntity> findAll() {
        List<AuthorEntity> list = new ArrayList<>();
        authorEntityRepository.findAll().forEach(list::add);
        return list;
    }
    
    @Override
    public Optional<AuthorEntity> findOne(Long id) {
        return  authorEntityRepository.findById(id);
    }

    @Override
    public boolean isExists(Long id) {
        return authorEntityRepository.existsById(id);
    }

    @Override
    public AuthorEntity partialUpdate(Long id, AuthorEntity authorEntity) {
        authorEntity.setId(id);
        return authorEntityRepository.findById(id).map(existingAuthor -> {
            Optional.ofNullable(authorEntity.getAge()) 
                    .ifPresent(existingAuthor::setAge);

            Optional.ofNullable(authorEntity.getName())
                    .ifPresent(existingAuthor::setName);
            return authorEntityRepository.save(existingAuthor);
        }).orElseThrow(() -> new RuntimeException("Partial Update Error: Author does not exist"));
    }

    @Override
    public void delete(Long id) {
        authorEntityRepository.deleteById(id);
    }
}
