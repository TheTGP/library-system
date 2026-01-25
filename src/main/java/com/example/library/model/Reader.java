package com.example.library.model;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "readers")
public class Reader extends User {

    @Column(name = "library_card_number", unique = true, nullable = false)
    private String libraryCardNumber;

    @Column(name = "is_active")
    private boolean isActive = true;

    @ManyToMany
    @JoinTable(
            name = "reader_borrowed_items",
            joinColumns = @JoinColumn(name = "reader_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<LibraryItem> borrowedItems = new ArrayList<>();

    // Конструкторы
    public Reader() {
    }

    public Reader(String fullName, String phone, String libraryCardNumber) {
        super(fullName, phone);
        this.libraryCardNumber = libraryCardNumber;
    }

    // Геттеры и сеттеры
    public String getLibraryCardNumber() {
        return libraryCardNumber;
    }

    public void setLibraryCardNumber(String libraryCardNumber) {
        this.libraryCardNumber = libraryCardNumber;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public List<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public void setBorrowedItems(List<LibraryItem> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }

    @Override
    public String toString() {
        return "Reader{" +
                "libraryCardNumber='" + libraryCardNumber + '\'' +
                ", isActive=" + isActive +
                ", borrowedItems=" + borrowedItems +
                "} " + super.toString();
    }
}