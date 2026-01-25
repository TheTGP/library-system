package com.example.library.service;

import com.example.library.model.DVD;
import com.example.library.repository.DVDRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DVDService {

    private final DVDRepository dvdRepository;

    public DVDService(DVDRepository dvdRepository) {
        this.dvdRepository = dvdRepository;
    }

    public List<DVD> getAllDVDs() {
        return dvdRepository.findAll();
    }

    public DVD getDVDById(Long id) {
        return dvdRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DVD не найден с id: " + id));
    }

    @Transactional
    public DVD saveDVD(DVD dvd) {
        return dvdRepository.save(dvd);
    }

    @Transactional
    public void deleteDVD(Long id) {
        dvdRepository.deleteById(id);
    }
}