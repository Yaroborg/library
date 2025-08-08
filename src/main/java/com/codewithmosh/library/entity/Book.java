package com.codewithmosh.library.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @SequenceGenerator(name = "book_sequence", sequenceName = "book_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "book_sequence")
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "publishedDate")
    private LocalDate publishedDate;

    @ManyToOne
    @JoinColumn(name = "author_id", referencedColumnName = "id")
    private Author author;

    public Book(Long id, String title, LocalDate publishedDate, Author author) {
        this.id = id;
        this.title = title;
        this.publishedDate = publishedDate;
        this.author = author;
    }


    public Book() {

    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public LocalDate getPublishedDate() {

        return publishedDate;
    }

    public void setPublishedDate(LocalDate publishedDate) {

        this.publishedDate = publishedDate;
    }

    public Author getAuthor() {

        return author;
    }

    public void setAuthor(Author author) {

        this.author = author;
    }

    @Override
    public String toString() {

        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publishedDate=" + publishedDate +
                ", author=" + author +
                '}';
    }

}
