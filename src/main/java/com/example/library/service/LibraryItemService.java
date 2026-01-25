package com.example.library.service;

import com.example.library.model.LibraryItem;
import com.example.library.repository.LibraryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryItemService {

    private final LibraryItemRepository libraryItemRepository;

    public LibraryItemService(LibraryItemRepository libraryItemRepository) {
        this.libraryItemRepository = libraryItemRepository;
    }

    public List<LibraryItem> getAllItems() {
        return libraryItemRepository.findAll();
    }

    public LibraryItem getItemById(Long id) {
        return libraryItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Материал не найден с id: " + id));
    }

    @Transactional
    public LibraryItem saveItem(LibraryItem item) {
        if (item.getArrivalDate() == null) {
            item.setArrivalDate(LocalDate.now());
        }
        return libraryItemRepository.save(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        libraryItemRepository.deleteById(id);
    }

    public List<LibraryItem> searchByTitle(String title) {
        return libraryItemRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<LibraryItem> findByInventoryNumber(String inventoryNumber) {
        return libraryItemRepository.findByInventoryNumber(inventoryNumber);
    }

    public List<LibraryItem> findByPublisher(String publisher) {
        return libraryItemRepository.findByPublisherContainingIgnoreCase(publisher);
    }

    public List<LibraryItem> findByPublicationYear(Integer year) {
        return libraryItemRepository.findByPublicationYear(year);
    }

    public List<LibraryItem> findAvailableItems() {
        return libraryItemRepository.findByAvailableTrue();
    }

    public List<LibraryItem> findUnavailableItems() {
        return libraryItemRepository.findByAvailableFalse();
    }

    @Transactional
    public LibraryItem updateAvailability(Long id, boolean available) {
        LibraryItem item = getItemById(id);
        item.setAvailable(available);
        return libraryItemRepository.save(item);
    }

    public Long countAllItems() {
        return libraryItemRepository.count();
    }

    public Long countAvailableItems() {
        return libraryItemRepository.countByAvailableTrue();
    }

    public List<LibraryItem> findItemsByArrivalDateBetween(LocalDate startDate, LocalDate endDate) {
        return libraryItemRepository.findByArrivalDateBetween(startDate, endDate);
    }

    public List<LibraryItem> findItemsArrivedAfter(LocalDate date) {
        return libraryItemRepository.findByArrivalDateAfter(date);
    }
}