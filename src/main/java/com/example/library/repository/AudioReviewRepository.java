package com.example.library.repository;

import com.example.library.model.AudioReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AudioReviewRepository extends JpaRepository<AudioReview, Long> {

    List<AudioReview> findByItemId(Long itemId);
    List<AudioReview> findByReaderId(Long readerId);

    @Query("SELECT AVG(ar.soundQuality) FROM AudioReview ar WHERE ar.item.id = :itemId")
    Double findAverageSoundQualityByItemId(@Param("itemId") Long itemId);

    @Query("SELECT AVG(ar.rating) FROM AudioReview ar WHERE ar.item.id = :itemId")
    Double findAverageRatingByItemId(@Param("itemId") Long itemId);

    List<AudioReview> findByRatingBetween(Integer minRating, Integer maxRating);
    List<AudioReview> findBySoundQualityGreaterThanEqual(Integer minSoundQuality);
}