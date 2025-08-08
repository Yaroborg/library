package com.codewithmosh.library.service;

import com.codewithmosh.library.DTO.BookDTO;
import com.codewithmosh.library.entity.Author;
import com.codewithmosh.library.entity.Book;
import com.codewithmosh.library.repository.AuthorRepository;
import com.codewithmosh.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.util.List;


@Service
public class BookService {

    private final BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {

        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }

    public Book createBook(Book book) {

        if (book.getId() != null) {
            throw new IllegalArgumentException("Невозможно создать книгу c id");
        } else
            return bookRepository.save(book);

    }

    public void deleteBook(Long id) {

        if (bookRepository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("Книга с id " + id + " не найдена");
        }
        bookRepository.deleteById(id);
    }

    @Transactional
    public Book updateBook(Long id, Book updatedBook) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книга с id " + id + " не найдена"));
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPublishedDate(updatedBook.getPublishedDate());
        return book;
    }


    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));
    }

    public List<Book> findByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    public List<Book> getBooksPublishedAfter(LocalDate date) {
        return bookRepository.findByPublishedDateAfter(date);
    }



    public Book createBookWithAuthor(Book book) {
        Author author = book.getAuthor(); // Получаем автора из книги

        // Ищем автора по имени и фамилии
        Author existingAuthor = authorRepository.findByNameAndSurname(author.getName(), author.getSurname());

        if (existingAuthor != null) {
            // Если автор уже есть в базе, используем его
            book.setAuthor(existingAuthor);
        } else {
            // Если автора нет, сохраняем нового
            authorRepository.save(author);
            book.setAuthor(author);
        }

        return bookRepository.save(book); // Сохраняем книгу с правильным автором
    }

    public Book createBookWithAuthorId(BookDTO bookDTO) {
        Author author = authorRepository.findById(bookDTO.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Автор не найден"));

        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setPublishedDate(bookDTO.getPublishedDate());
        book.setAuthor(author);

        return bookRepository.save(book);
    }

}
