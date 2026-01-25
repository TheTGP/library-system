package com.example.library.model;

import javax.persistence.*;

@Entity
@Table(name = "audio_reviews")
public class AudioReview extends ContentRating {

    @Column(name = "sound_quality")
    private Integer soundQuality;

    // Конструкторы
    public AudioReview() {
    }

    public AudioReview(Integer rating, Reader reader, LibraryItem item, Integer soundQuality) {
        // Используем сеттер родительского класса для установки рейтинга
        super(rating, reader, item);
        setSoundQuality(soundQuality);
    }

    // Геттеры и сеттеры
    public Integer getSoundQuality() {
        return soundQuality;
    }

    public void setSoundQuality(Integer soundQuality) {
        if (soundQuality != null && soundQuality >= 1 && soundQuality <= 5) {
            this.soundQuality = soundQuality;
        } else {
            this.soundQuality = 3;
        }
    }

    public Double calculateOverallScore() {
        // Используем геттер родительского класса для получения рейтинга
        return (getRating() + soundQuality) / 2.0;
    }

    @Override
    public String toString() {
        return "AudioReview{" +
                "id=" + getId() +
                ", rating=" + getRating() +
                ", ratingDate=" + getRatingDate() +
                ", comment='" + getComment() + '\'' +
                ", reader=" + getReader() +
                ", item=" + getItem() +
                ", soundQuality=" + soundQuality +
                '}';
    }
}