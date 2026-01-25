package com.example.library.service;

import com.example.library.model.TextReview;
import com.example.library.repository.TextReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TextReviewService {

    private final TextReviewRepository textReviewRepository;

    public TextReviewService(TextReviewRepository textReviewRepository) {
        this.textReviewRepository = textReviewRepository;
    }

    public List<TextReview> getAllTextReviews() {
        return textReviewRepository.findAll();
    }

    public TextReview getTextReviewById(Long id) {
        return textReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Текстовый отзыв не найден с ID: " + id));
    }

    public TextReview saveTextReview(TextReview textReview) {
        return textReviewRepository.save(textReview);
    }

    public void deleteTextReview(Long id) {
        textReviewRepository.deleteById(id);
    }
}