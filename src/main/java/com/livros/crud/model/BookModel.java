package com.livros.crud.model;

import java.time.LocalDateTime;

public class BookModel {
    private Long id;
    private String title;
    private Integer publicationYear;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BookModel(Long id, String title, Integer publicationYear) {
        this.id = id;
        this.title = title;
        this.publicationYear = publicationYear;
        this.createdAt = LocalDateTime.now();
    }

    public BookModel(String title, Integer publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.createdAt = LocalDateTime.now();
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

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "BookModel{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
