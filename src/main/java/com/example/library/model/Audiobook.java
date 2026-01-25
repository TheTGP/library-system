package com.example.library.model;

import javax.persistence.*;

@Entity
@Table(name = "audiobooks")
public class Audiobook extends LibraryItem {

    @Column(name = "narrator")
    private String narrator;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "language")
    private String language;

    // Конструкторы
    public Audiobook() {
    }

    public Audiobook(String inventoryNumber, String title, String narrator) {
        super(inventoryNumber, title);
        this.narrator = narrator;
    }

    // Геттеры и сеттеры
    public String getNarrator() {
        return narrator;
    }

    public void setNarrator(String narrator) {
        this.narrator = narrator;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String getType() {
        return "Аудиокнига";
    }

    @Override
    public String toString() {
        return "Audiobook{" +
                "narrator='" + narrator + '\'' +
                ", duration=" + duration +
                ", language='" + language + '\'' +
                "} " + super.toString();
    }
}