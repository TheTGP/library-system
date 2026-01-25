package com.example.library.model;

import javax.persistence.*;

@Entity
@Table(name = "dvds")
public class DVD extends LibraryItem {

    @Column(name = "director")
    private String director;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "genre")
    private String genre;

    // Конструкторы
    public DVD() {
    }

    public DVD(String inventoryNumber, String title, String director) {
        super(inventoryNumber, title);
        this.director = director;
    }

    // Геттеры и сеттеры
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public String toString() {
        return "DVD{" +
                "director='" + director + '\'' +
                ", duration=" + duration +
                ", genre='" + genre + '\'' +
                "} " + super.toString();
    }
}