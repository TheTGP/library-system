package com.example.library.model;

import javax.persistence.*;

@Entity
@Table(name = "books")
public class Book extends LibraryItem {

    @Column(name = "author")
    private String author;

    @Column(name = "isbn", unique = true)
    private String isbn;

    @Column(name = "page_count")
    private Integer pageCount;

    // Конструкторы
    public Book() {
    }

    public Book(String inventoryNumber, String title, String author) {
        super(inventoryNumber, title);
        this.author = author;
    }

    // Геттеры и сеттеры
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    @Override
    public String getType() {
        return "Книга";
    }

    @Override
    public String toString() {
        return "Book{" +
                "author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", pageCount=" + pageCount +
                "} " + super.toString();
    }
}