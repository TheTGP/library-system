
//package com.example.library.model;
//
//import javax.persistence.*;
//import java.time.LocalDate;
//
//@MappedSuperclass
//public abstract class ContentRating {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(name = "rating", nullable = false)
//    protected Integer rating; // Изменено с private на protected
//
//    @Column(name = "rating_date")
//    private LocalDate ratingDate = LocalDate.now();
//
//    @Column(name = "comment")
//    private String comment;
//
//    @ManyToOne
//    @JoinColumn(name = "reader_id", nullable = false)
//    private Reader reader;
//
//    @ManyToOne
//    @JoinColumn(name = "item_id", nullable = false)
//    private LibraryItem item;
//
//    // Конструкторы
//    public ContentRating() {
//    }
//
//    public ContentRating(Integer rating, Reader reader, LibraryItem item) {
//        setRating(rating);
//        this.reader = reader;
//        this.item = item;
//    }
//
//    // Геттеры и сеттеры
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public Integer getRating() {
//        return rating;
//    }
//
//    public void setRating(Integer rating) {
//        if (rating != null && rating >= 1 && rating <= 5) {
//            this.rating = rating;
//        } else {
//            this.rating = 3;
//        }
//    }
//
//    public LocalDate getRatingDate() {
//        return ratingDate;
//    }
//
//    public void setRatingDate(LocalDate ratingDate) {
//        this.ratingDate = ratingDate;
//    }
//
//    public String getComment() {
//        return comment;
//    }
//
//    public void setComment(String comment) {
//        this.comment = comment;
//    }
//
//    public Reader getReader() {
//        return reader;
//    }
//
//    public void setReader(Reader reader) {
//        this.reader = reader;
//    }
//
//    public LibraryItem getItem() {
//        return item;
//    }
//
//    public void setItem(LibraryItem item) {
//        this.item = item;
//    }
//
//    @Override
//    public String toString() {
//        return "ContentRating{" +
//                "id=" + id +
//                ", rating=" + rating +
//                ", ratingDate=" + ratingDate +
//                ", comment='" + comment + '\'' +
//                ", reader=" + reader +
//                ", item=" + item +
//                '}';
//    }
//}
package com.example.library.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "content_ratings")
@Inheritance(strategy = InheritanceType.JOINED) // или SINGLE_TABLE
public abstract class ContentRating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rating", nullable = false)
    private Integer rating;

    @Column(name = "rating_date")
    private LocalDate ratingDate = LocalDate.now();

    @Column(name = "comment")
    private String comment;

    @ManyToOne
    @JoinColumn(name = "reader_id", nullable = false)
    private Reader reader;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private LibraryItem item;


     //Конструкторы
    public ContentRating() {
    }

    public ContentRating(Integer rating, Reader reader, LibraryItem item) {
        setRating(rating);
        this.reader = reader;
        this.item = item;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        if (rating != null && rating >= 1 && rating <= 5) {
            this.rating = rating;
        } else {
            this.rating = 3;
        }
    }

    public LocalDate getRatingDate() {
        return ratingDate;
    }

    public void setRatingDate(LocalDate ratingDate) {
        this.ratingDate = ratingDate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "ContentRating{" +
                "id=" + id +
                ", rating=" + rating +
                ", ratingDate=" + ratingDate +
                ", comment='" + comment + '\'' +
                ", reader=" + reader +
                ", item=" + item +
                '}';
    }
}