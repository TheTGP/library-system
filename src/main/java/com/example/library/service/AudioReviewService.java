package com.example.library.service;

import com.example.library.model.AudioReview;
import com.example.library.model.LibraryItem;
import com.example.library.model.Reader;
import com.example.library.repository.AudioReviewRepository;
import com.example.library.repository.LibraryItemRepository;
import com.example.library.repository.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AudioReviewService {

    private final AudioReviewRepository audioReviewRepository;
    private final LibraryItemRepository libraryItemRepository;
    private final ReaderRepository readerRepository;

    public AudioReviewService(AudioReviewRepository audioReviewRepository,
                              LibraryItemRepository libraryItemRepository,
                              ReaderRepository readerRepository) {
        this.audioReviewRepository = audioReviewRepository;
        this.libraryItemRepository = libraryItemRepository;
        this.readerRepository = readerRepository;
    }

    public List<AudioReview> getAllAudioReviews() {
        return audioReviewRepository.findAll();
    }

    public AudioReview getAudioReviewById(Long id) {
        return audioReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Аудиоотзыв не найден с id: " + id));
    }

    public List<AudioReview> getReviewsByItemId(Long itemId) {
        return audioReviewRepository.findByItemId(itemId);
    }

    public List<AudioReview> getReviewsByReaderId(Long readerId) {
        return audioReviewRepository.findByReaderId(readerId);
    }

    @Transactional
    public AudioReview saveAudioReview(AudioReview audioReview, Long itemId, Long readerId) {
        LibraryItem item = libraryItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Материал не найден с id: " + itemId));
        Reader reader = readerRepository.findById(readerId)
                .orElseThrow(() -> new RuntimeException("Читатель не найден с id: " + readerId));

        audioReview.setItem(item);
        audioReview.setReader(reader);

        return audioReviewRepository.save(audioReview);
    }

    @Transactional
    public AudioReview updateAudioReview(Long id, AudioReview audioReviewDetails) {
        AudioReview audioReview = getAudioReviewById(id);

        audioReview.setRating(audioReviewDetails.getRating());
        audioReview.setComment(audioReviewDetails.getComment());
        audioReview.setSoundQuality(audioReviewDetails.getSoundQuality());

        return audioReviewRepository.save(audioReview);
    }

    @Transactional
    public void deleteAudioReview(Long id) {
        audioReviewRepository.deleteById(id);
    }

    public Double getAverageSoundQualityByItem(Long itemId) {
        return audioReviewRepository.findAverageSoundQualityByItemId(itemId);
    }

    public Double getOverallAverageScoreByItem(Long itemId) {
        List<AudioReview> reviews = getReviewsByItemId(itemId);
        if (reviews.isEmpty()) {
            return 0.0;
        }

        double total = reviews.stream()
                .mapToDouble(AudioReview::calculateOverallScore)
                .sum();

        return total / reviews.size();
    }
}