package com.codewithmosh.library.config;
import com.codewithmosh.library.entity.Book;
import com.codewithmosh.library.repository.BookRepository;
import com.codewithmosh.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class BookConfig {

    private final BookRepository bookRepository;

    @Autowired
    public BookConfig(BookRepository bookRepository) {

        this.bookRepository = bookRepository;
    }


}

