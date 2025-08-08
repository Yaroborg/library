package com.codewithmosh.library.DTO;
import java.time.LocalDate;

public class BookDTO {
    private String title;
    private LocalDate publishedDate;
    private Long authorId;

    public BookDTO() {}

    // Конструктор со всеми полями (опционально, для удобства)
    public BookDTO(String title, LocalDate publishedDate, Long authorId) {
        this.title = title;
        this.publishedDate = publishedDate;
        this.authorId = authorId;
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

    public Long getAuthorId() {

        return authorId;
    }

    public void setAuthorId(Long authorId) {

        this.authorId = authorId;
    }

}

