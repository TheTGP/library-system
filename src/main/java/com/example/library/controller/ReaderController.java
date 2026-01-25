package com.example.library.controller;

import com.example.library.model.Reader;
import com.example.library.service.LibraryItemService;
import com.example.library.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/readers")
public class ReaderController {

    private final ReaderService readerService;
    private final LibraryItemService libraryItemService;

    public ReaderController(ReaderService readerService,
                            LibraryItemService libraryItemService) {
        this.readerService = readerService;
        this.libraryItemService = libraryItemService;
    }

    @GetMapping
    public String listReaders(Model model,
                              @RequestParam(required = false) String search,
                              @RequestParam(required = false) Boolean active) {
        List<Reader> readers;

        if (search != null && !search.isEmpty()) {
            readers = readerService.searchReaders(search);
        } else if (active != null) {
            if (active) {
                readers = readerService.findActiveReaders();
            } else {
                readers = readerService.findInactiveReaders();
            }
        } else {
            readers = readerService.getAllReaders();
        }

        Long totalCount = readerService.countAllReaders();
        Long activeCount = readerService.countActiveReaders();
        Long inactiveCount = readerService.countInactiveReaders();

        model.addAttribute("readers", readers);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("activeCount", activeCount);
        model.addAttribute("inactiveCount", inactiveCount);

        return "readers/list";
    }

    @GetMapping("/{id}")
    public String viewReader(@PathVariable Long id, Model model) {
        Reader reader = readerService.getReaderById(id);
        model.addAttribute("reader", reader);
        return "readers/detail";
    }

    @GetMapping("/create")
    public String createReaderForm(Model model) {
        model.addAttribute("reader", new Reader());
        return "readers/create";
    }

    @PostMapping("/create")
    public String createReader(@ModelAttribute Reader reader,
                               RedirectAttributes redirectAttributes) {
        try {
            readerService.saveReader(reader);
            redirectAttributes.addFlashAttribute("success", "Читатель успешно добавлен!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/readers/create";
        }
        return "redirect:/readers";
    }

    @GetMapping("/edit/{id}")
    public String editReaderForm(@PathVariable Long id, Model model) {
        Reader reader = readerService.getReaderById(id);
        model.addAttribute("reader", reader);
        return "readers/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateReader(@PathVariable Long id,
                               @ModelAttribute Reader reader,
                               RedirectAttributes redirectAttributes) {
        try {
            readerService.updateReader(id, reader);
            redirectAttributes.addFlashAttribute("success", "Данные читателя успешно обновлены!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/readers/edit/" + id;
        }
        return "redirect:/readers/" + id;
    }

    @GetMapping("/toggle-status/{id}")
    public String toggleReaderStatus(@PathVariable Long id,
                                     RedirectAttributes redirectAttributes) {
        try {
            Reader reader = readerService.toggleReaderStatus(id);
            String status = reader.isActive() ? "активен" : "неактивен";
            redirectAttributes.addFlashAttribute("success",
                    "Статус читателя изменен на: " + status);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/readers/" + id;
    }

    @GetMapping("/delete/{id}")
    public String deleteReader(@PathVariable Long id,
                               RedirectAttributes redirectAttributes) {
        try {
            readerService.deleteReader(id);
            redirectAttributes.addFlashAttribute("success", "Читатель успешно удален!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/readers";
    }

    @GetMapping("/borrow/{readerId}")
    public String showBorrowForm(@PathVariable Long readerId, Model model) {
        Reader reader = readerService.getReaderById(readerId);
        List<?> availableItems = libraryItemService.findAvailableItems();

        model.addAttribute("reader", reader);
        model.addAttribute("availableItems", availableItems);

        return "readers/borrow";
    }

    @PostMapping("/borrow/{readerId}")
    public String borrowItem(@PathVariable Long readerId,
                             @RequestParam Long itemId,
                             RedirectAttributes redirectAttributes) {
        try {
            readerService.borrowItem(readerId, itemId);
            redirectAttributes.addFlashAttribute("success", "Материал успешно выдан читателю!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/readers/" + readerId;
    }

    @PostMapping("/return/{readerId}/{itemId}")
    public String returnItem(@PathVariable Long readerId,
                             @PathVariable Long itemId,
                             RedirectAttributes redirectAttributes) {
        try {
            readerService.returnItem(readerId, itemId);
            redirectAttributes.addFlashAttribute("success", "Материал успешно возвращен!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/readers/" + readerId;
    }

    @GetMapping("/active")
    public String listActiveReaders(Model model) {
        List<Reader> readers = readerService.findActiveReaders();
        model.addAttribute("readers", readers);
        model.addAttribute("isActive", true);
        return "readers/list-active";
    }

    @GetMapping("/inactive")
    public String listInactiveReaders(Model model) {
        List<Reader> readers = readerService.findInactiveReaders();
        model.addAttribute("readers", readers);
        model.addAttribute("isActive", false);
        return "readers/list-inactive";
    }

    @GetMapping("/with-borrowed")
    public String listReadersWithBorrowedItems(Model model) {
        List<Reader> readers = readerService.findReadersWithBorrowedItems();
        model.addAttribute("readers", readers);
        return "readers/list-with-borrowed";
    }

    @GetMapping("/without-borrowed")
    public String listReadersWithoutBorrowedItems(Model model) {
        List<Reader> readers = readerService.findReadersWithoutBorrowedItems();
        model.addAttribute("readers", readers);
        return "readers/list-without-borrowed";
    }

    @GetMapping("/search")
    public String searchReaders(@RequestParam String keyword, Model model) {
        List<Reader> readers = readerService.searchReaders(keyword);
        model.addAttribute("readers", readers);
        model.addAttribute("keyword", keyword);
        return "readers/search-results";
    }

    @GetMapping("/statistics")
    public String showStatistics(Model model) {
        Long totalCount = readerService.countAllReaders();
        Long activeCount = readerService.countActiveReaders();
        Long inactiveCount = readerService.countInactiveReaders();
        List<Reader> readersWithBorrowed = readerService.findReadersWithBorrowedItems();
        List<Reader> readersWithoutBorrowed = readerService.findReadersWithoutBorrowedItems();

        model.addAttribute("totalCount", totalCount);
        model.addAttribute("activeCount", activeCount);
        model.addAttribute("inactiveCount", inactiveCount);
        model.addAttribute("readersWithBorrowedCount", readersWithBorrowed.size());
        model.addAttribute("readersWithoutBorrowedCount", readersWithoutBorrowed.size());

        return "readers/statistics";
    }
}