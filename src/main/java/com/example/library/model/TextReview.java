package com.example.library.model;

import javax.persistence.*;

@Entity
@Table(name = "text_reviews")
public class TextReview extends ContentRating {

    @Column(name = "review_text", columnDefinition = "TEXT")
    private String reviewText;

    // Конструкторы
    public TextReview() {
    }

    public TextReview(Integer rating, Reader reader, LibraryItem item, String reviewText) {
        super(rating, reader, item);
        this.reviewText = reviewText;
    }

    // Геттеры и сеттеры
    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    @Override
    public String toString() {
        return "TextReview{" +
                "reviewText='" + reviewText + '\'' +
                "} " + super.toString();
    }
}