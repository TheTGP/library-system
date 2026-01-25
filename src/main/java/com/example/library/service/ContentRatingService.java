package com.example.library.service;

import com.example.library.model.ContentRating;
import com.example.library.repository.ContentRatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ContentRatingService {

    private final ContentRatingRepository contentRatingRepository;

    public ContentRatingService(ContentRatingRepository contentRatingRepository) {
        this.contentRatingRepository = contentRatingRepository;
    }

    public List<ContentRating> getAllContentRatings() {
        return contentRatingRepository.findAll();
    }

    public ContentRating getContentRatingById(Long id) {
        return contentRatingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Рейтинг контента не найден с ID: " + id));
    }

    public ContentRating saveContentRating(ContentRating contentRating) {
        return contentRatingRepository.save(contentRating);
    }

    public void deleteContentRating(Long id) {
        contentRatingRepository.deleteById(id);
    }
}