package com.example.library.service;

import com.example.library.model.*;
import com.example.library.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class CatalogService {

    private final ReaderRepository readerRepository;
    private final BookRepository bookRepository;
    private final DVDRepository dvdRepository;
    private final AudiobookRepository audiobookRepository;
    private final ContentRatingRepository contentRatingRepository;
    private final LibraryItemRepository libraryItemRepository;

    public CatalogService(ReaderRepository readerRepository,
                          BookRepository bookRepository,
                          DVDRepository dvdRepository,
                          AudiobookRepository audiobookRepository,
                          ContentRatingRepository contentRatingRepository,
                          LibraryItemRepository libraryItemRepository) {
        this.readerRepository = readerRepository;
        this.bookRepository = bookRepository;
        this.dvdRepository = dvdRepository;
        this.audiobookRepository = audiobookRepository;
        this.contentRatingRepository = contentRatingRepository;
        this.libraryItemRepository = libraryItemRepository;
    }

    @PostConstruct
    public void initializeSampleData() {
        if (readerRepository.count() == 0) {
            // Создаем читателей
            Reader reader1 = new Reader("Иванов Иван Иванович", "+7-900-123-45-67", "R001");
            readerRepository.save(reader1);

            Reader reader2 = new Reader("Петрова Анна Сергеевна", "+7-901-234-56-78", "R002");
            readerRepository.save(reader2);

            // Создаем книги
            Book book1 = new Book("BK001", "Мастер и Маргарита", "Михаил Булгаков");
            book1.setPublicationYear(1967);
            book1.setPublisher("Художественная литература");
            book1.setIsbn("978-5-699-12345-6");
            book1.setPageCount(480);
            bookRepository.save(book1);

            Book book2 = new Book("BK002", "1984", "Джордж Оруэлл");
            book2.setPublicationYear(1949);
            book2.setPublisher("Secker & Warburg");
            book2.setIsbn("978-0-452-28423-4");
            book2.setPageCount(328);
            bookRepository.save(book2);

            // Создаем DVD
            DVD dvd1 = new DVD("DV001", "Побег из Шоушенка", "Фрэнк Дарабонт");
            dvd1.setPublicationYear(1994);
            dvd1.setPublisher("Columbia Pictures");
            dvd1.setDuration(142);
            dvd1.setGenre("Драма");
            dvdRepository.save(dvd1);

            // Создаем аудиокниги
            Audiobook audio1 = new Audiobook("AB001", "Преступление и наказание", "Александр Клюквин");
            audio1.setPublicationYear(1866);
            audio1.setPublisher("Русская классика");
            audio1.setDuration(1260);
            audio1.setLanguage("Русский");
            audiobookRepository.save(audio1);

            // Создаем оценки
            TextReview review1 = new TextReview(5, reader1, book1, "Великолепная книга! Перечитываю каждый год.");
            review1.setComment("Отличная книга");
            contentRatingRepository.save(review1);

            AudioReview review2 = new AudioReview(4, reader2, audio1, 5);
            review2.setComment("Хорошее качество звука");
            contentRatingRepository.save(review2);

            TextReview review3 = new TextReview(4, reader1, dvd1, "Отличный фильм, но книга лучше.");
            review3.setComment("Хороший фильм");
            contentRatingRepository.save(review3);
        }
    }

    // Методы для получения данных
    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<DVD> getAllDVDs() {
        return dvdRepository.findAll();
    }

    public List<Audiobook> getAllAudiobooks() {
        return audiobookRepository.findAll();
    }

    public List<LibraryItem> getAllItems() {
        return libraryItemRepository.findAll();
    }

    public List<ContentRating> getAllRatings() {
        return contentRatingRepository.findAll();
    }

    // Методы для сохранения
    public Reader saveReader(Reader reader) {
        return readerRepository.save(reader);
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public DVD saveDVD(DVD dvd) {
        return dvdRepository.save(dvd);
    }

    public Audiobook saveAudiobook(Audiobook audiobook) {
        return audiobookRepository.save(audiobook);
    }

    public ContentRating saveRating(ContentRating rating) {
        return contentRatingRepository.save(rating);
    }

    // Методы для поиска по ID
    public Reader findReaderById(Long id) {
        return readerRepository.findById(id).orElse(null);
    }

    public Book findBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public DVD findDVDById(Long id) {
        return dvdRepository.findById(id).orElse(null);
    }

    public Audiobook findAudiobookById(Long id) {
        return audiobookRepository.findById(id).orElse(null);
    }

    public LibraryItem findItemById(Long id) {
        return libraryItemRepository.findById(id).orElse(null);
    }

    public ContentRating findRatingById(Long id) {
        return contentRatingRepository.findById(id).orElse(null);
    }

    // Методы для удаления
    public void deleteReader(Long id) {
        readerRepository.deleteById(id);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public void deleteDVD(Long id) {
        dvdRepository.deleteById(id);
    }

    public void deleteAudiobook(Long id) {
        audiobookRepository.deleteById(id);
    }

    public void deleteItem(Long id) {
        libraryItemRepository.deleteById(id);
    }

    public void deleteRating(Long id) {
        contentRatingRepository.deleteById(id);
    }
}