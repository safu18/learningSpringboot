package com.safaiet.database.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.safaiet.database.domain.entities.AuthorEntity;

@Repository
public interface AuthorEntityRepository extends CrudRepository<AuthorEntity, Long> {
    
    public Iterable<AuthorEntity> ageLessThan(int age);
    
    @Query("SELECT a from AuthorEntity a where a.age > ?1")
    public Iterable<AuthorEntity> findAuthorWithAgeGreaterThan(int age);
}
