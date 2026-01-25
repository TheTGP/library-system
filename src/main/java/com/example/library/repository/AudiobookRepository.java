package com.example.library.repository;

import com.example.library.model.Audiobook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AudiobookRepository extends JpaRepository<Audiobook, Long> {
    List<Audiobook> findByNarratorContainingIgnoreCase(String narrator);
    List<Audiobook> findByLanguage(String language);
    List<Audiobook> findByTitleContainingIgnoreCase(String title);
}