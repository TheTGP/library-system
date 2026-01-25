package com.example.library.repository;

import com.example.library.model.TextReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TextReviewRepository extends JpaRepository<TextReview, Long> {
    List<TextReview> findByReviewTextContainingIgnoreCase(String text);
}