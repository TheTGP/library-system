package com.example.library.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "library_items")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class LibraryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "inventory_number", unique = true, nullable = false)
    private String inventoryNumber;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "publication_year")
    private Integer publicationYear; // переименовали поле

    @Column(name = "publisher")
    private String publisher;

    @Column(name = "arrival_date")
    private LocalDate arrivalDate = LocalDate.now();

    @Column(name = "is_available")
    private boolean available = true;

    // Конструкторы
    public LibraryItem() {
    }

    public LibraryItem(String inventoryNumber, String title) {
        this.inventoryNumber = inventoryNumber;
        this.title = title;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInventoryNumber() {
        return inventoryNumber;
    }

    public void setInventoryNumber(String inventoryNumber) {
        this.inventoryNumber = inventoryNumber;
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


    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(LocalDate arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "LibraryItem{" +
                "id=" + id +
                ", inventoryNumber='" + inventoryNumber + '\'' +
                ", title='" + title + '\'' +
                ", year=" + publicationYear +
                ", publisher='" + publisher + '\'' +
                ", arrivalDate=" + arrivalDate +
                ", available=" + available +
                '}';
    }
}