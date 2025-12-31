package com.utheinlwin.springbootapi.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utheinlwin.springbootapi.models.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
