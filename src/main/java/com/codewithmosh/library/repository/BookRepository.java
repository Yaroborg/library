package com.codewithmosh.library.repository;
import com.codewithmosh.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorId(Long authorId);

    List<Book> findByPublishedDateAfter(LocalDate date);



}
