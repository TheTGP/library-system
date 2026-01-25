package com.example.library.repository;

import com.example.library.model.ContentRating;
import com.example.library.model.LibraryItem;
import com.example.library.model.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRatingRepository extends JpaRepository<ContentRating, Long> {
    List<ContentRating> findByItem(LibraryItem item);
    List<ContentRating> findByReader(Reader reader);
    List<ContentRating> findByItemAndRatingGreaterThanEqual(LibraryItem item, Integer minRating);
}