package com.example.library.repository;

import com.example.library.model.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {

    List<Reader> findByFullNameContainingIgnoreCase(String name);

    Optional<Reader> findByLibraryCardNumber(String libraryCardNumber);

    List<Reader> findByIsActiveTrue();

    List<Reader> findByIsActiveFalse();

    Long countByIsActiveTrue();

    Long countByIsActiveFalse();

    List<Reader> findByBorrowedItemsIsNotEmpty();

    List<Reader> findByBorrowedItemsIsEmpty();

    boolean existsByLibraryCardNumber(String libraryCardNumber);

    @Query("SELECT r FROM Reader r WHERE " +
            "LOWER(r.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.libraryCardNumber) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Reader> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT DISTINCT r FROM Reader r JOIN r.borrowedItems i WHERE i.id = :itemId")
    List<Reader> findReadersWhoBorrowedItem(@Param("itemId") Long itemId);

    @Query("SELECT r FROM Reader r WHERE SIZE(r.borrowedItems) > 0 ORDER BY SIZE(r.borrowedItems) DESC")
    List<Reader> findTopReadersByBorrowedItemsCount();
}