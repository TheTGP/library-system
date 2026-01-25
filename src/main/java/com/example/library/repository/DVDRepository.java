package com.example.library.repository;

import com.example.library.model.DVD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DVDRepository extends JpaRepository<DVD, Long> {
    List<DVD> findByDirectorContainingIgnoreCase(String director);
    List<DVD> findByGenre(String genre);
}