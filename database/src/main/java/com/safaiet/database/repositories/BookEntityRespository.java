package com.safaiet.database.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.safaiet.database.domain.entities.BookEntity;

@Repository
public interface BookEntityRespository extends CrudRepository<BookEntity, String>,
    PagingAndSortingRepository<BookEntity, String> {
}
