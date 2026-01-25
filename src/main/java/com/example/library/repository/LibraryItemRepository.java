package com.example.library.repository;

import com.example.library.model.LibraryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LibraryItemRepository extends JpaRepository<LibraryItem, Long> {

    // Методы поиска
    List<LibraryItem> findByTitleContainingIgnoreCase(String title);

    List<LibraryItem> findByInventoryNumber(String inventoryNumber);

    List<LibraryItem> findByPublisherContainingIgnoreCase(String publisher);

    List<LibraryItem> findByPublicationYear(Integer year);

    List<LibraryItem> findByAvailableTrue();

    List<LibraryItem> findByAvailableFalse();

    Long countByAvailableTrue();

    List<LibraryItem> findByArrivalDateBetween(LocalDate startDate, LocalDate endDate);

    List<LibraryItem> findByArrivalDateAfter(LocalDate date);

    List<LibraryItem> findByArrivalDateBefore(LocalDate date);

    // Поиск по типу (используя наследование)
    @Query("SELECT i FROM LibraryItem i WHERE TYPE(i) = :type")
    List<LibraryItem> findByType(@Param("type") Class<?> type);

    // Поиск по нескольким полям
    @Query("SELECT i FROM LibraryItem i WHERE " +
            "LOWER(i.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(i.publisher) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(i.inventoryNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<LibraryItem> searchByKeyword(@Param("keyword") String keyword);

    // Получение уникальных издателей
    @Query("SELECT DISTINCT i.publisher FROM LibraryItem i WHERE i.publisher IS NOT NULL")
    List<String> findDistinctPublishers();

    // Получение уникальных годов публикации
    @Query("SELECT DISTINCT i.publicationYear FROM LibraryItem i WHERE i.publicationYear IS NOT NULL ORDER BY i.publicationYear DESC")
    List<Integer> findDistinctPublicationYears();

    // Поиск по инвентарному номеру (точное совпадение)
    Optional<LibraryItem> findFirstByInventoryNumber(String inventoryNumber);

    // Проверка существования по инвентарному номеру
    boolean existsByInventoryNumber(String inventoryNumber);
}