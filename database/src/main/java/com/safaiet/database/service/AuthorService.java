package com.safaiet.database.service;

import java.util.List;
import java.util.Optional;

import com.safaiet.database.domain.entities.AuthorEntity;

public interface AuthorService {

    public AuthorEntity save(AuthorEntity authorEntity);

    public AuthorEntity save(Long id, AuthorEntity authorEntity);
    
    public List<AuthorEntity> findAll();

    public Optional<AuthorEntity> findOne(Long id);

    public boolean isExists(Long id);

    public AuthorEntity partialUpdate(Long id, AuthorEntity authorEntity);

    public void delete(Long id);
}
