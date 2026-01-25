package com.example.library.service;

import com.example.library.model.LibraryItem;
import com.example.library.model.Reader;
import com.example.library.repository.LibraryItemRepository;
import com.example.library.repository.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final LibraryItemRepository libraryItemRepository;

    public ReaderService(ReaderRepository readerRepository,
                         LibraryItemRepository libraryItemRepository) {
        this.readerRepository = readerRepository;
        this.libraryItemRepository = libraryItemRepository;
    }

    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    public Reader getReaderById(Long id) {
        return readerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Читатель не найден с id: " + id));
    }

    @Transactional
    public Reader saveReader(Reader reader) {
        return readerRepository.save(reader);
    }

    @Transactional
    public void deleteReader(Long id) {
        readerRepository.deleteById(id);
    }

    public List<Reader> searchByName(String name) {
        return readerRepository.findByFullNameContainingIgnoreCase(name);
    }

    public Reader findByLibraryCardNumber(String libraryCardNumber) {
        return readerRepository.findByLibraryCardNumber(libraryCardNumber)
                .orElseThrow(() -> new RuntimeException("Читатель с номером карты " + libraryCardNumber + " не найден"));
    }

    public List<Reader> findActiveReaders() {
        return readerRepository.findByIsActiveTrue();
    }

    public List<Reader> findInactiveReaders() {
        return readerRepository.findByIsActiveFalse();
    }

    @Transactional
    public Reader updateReader(Long id, Reader readerDetails) {
        Reader reader = getReaderById(id);

        reader.setFullName(readerDetails.getFullName());
        reader.setPhone(readerDetails.getPhone());
        reader.setLibraryCardNumber(readerDetails.getLibraryCardNumber());
        reader.setActive(readerDetails.isActive());

        return readerRepository.save(reader);
    }

    @Transactional
    public Reader toggleReaderStatus(Long id) {
        Reader reader = getReaderById(id);
        reader.setActive(!reader.isActive());
        return readerRepository.save(reader);
    }

    @Transactional
    public Reader borrowItem(Long readerId, Long itemId) {
        Reader reader = getReaderById(readerId);
        LibraryItem item = libraryItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Материал не найден с id: " + itemId));

        if (!item.isAvailable()) {
            throw new RuntimeException("Материал недоступен для выдачи");
        }

        if (!reader.isActive()) {
            throw new RuntimeException("Читатель не активен");
        }

        if (reader.getBorrowedItems().contains(item)) {
            throw new RuntimeException("Читатель уже взял этот материал");
        }

        reader.getBorrowedItems().add(item);
        item.setAvailable(false);

        libraryItemRepository.save(item);
        return readerRepository.save(reader);
    }

    @Transactional
    public Reader returnItem(Long readerId, Long itemId) {
        Reader reader = getReaderById(readerId);
        LibraryItem item = libraryItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Материал не найден с id: " + itemId));

        if (!reader.getBorrowedItems().contains(item)) {
            throw new RuntimeException("Читатель не брал этот материал");
        }

        reader.getBorrowedItems().remove(item);
        item.setAvailable(true);

        libraryItemRepository.save(item);
        return readerRepository.save(reader);
    }

    public Long countAllReaders() {
        return readerRepository.count();
    }

    public Long countActiveReaders() {
        return readerRepository.countByIsActiveTrue();
    }

    public Long countInactiveReaders() {
        return readerRepository.countByIsActiveFalse();
    }

    public List<Reader> findReadersWithBorrowedItems() {
        return readerRepository.findByBorrowedItemsIsNotEmpty();
    }

    public List<Reader> findReadersWithoutBorrowedItems() {
        return readerRepository.findByBorrowedItemsIsEmpty();
    }

    public boolean existsByLibraryCardNumber(String libraryCardNumber) {
        return readerRepository.existsByLibraryCardNumber(libraryCardNumber);
    }

    public List<Reader> searchReaders(String keyword) {
        return readerRepository.searchByKeyword(keyword);
    }
}