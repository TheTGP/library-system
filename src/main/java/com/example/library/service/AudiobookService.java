package com.example.library.service;

import com.example.library.model.Audiobook;
import com.example.library.repository.AudiobookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AudiobookService {

    private final AudiobookRepository audiobookRepository;

    public AudiobookService(AudiobookRepository audiobookRepository) {
        this.audiobookRepository = audiobookRepository;
    }

    public List<Audiobook> getAllAudiobooks() {
        return audiobookRepository.findAll();
    }

    public Audiobook getAudiobookById(Long id) {
        return audiobookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Аудиокнига не найдена с id: " + id));
    }

    @Transactional
    public Audiobook saveAudiobook(Audiobook audiobook) {
        return audiobookRepository.save(audiobook);
    }

    @Transactional
    public void deleteAudiobook(Long id) {
        audiobookRepository.deleteById(id);
    }

    public List<Audiobook> searchByNarrator(String narrator) {
        return audiobookRepository.findByNarratorContainingIgnoreCase(narrator);
    }

    public List<Audiobook> findByLanguage(String language) {
        return audiobookRepository.findByLanguage(language);
    }
}