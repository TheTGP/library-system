package com.example.library.controller;

import com.example.library.model.*;
import com.example.library.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ratings")
public class RatingController {

    private final CatalogService catalogService;

    public RatingController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public String showAllRatings(Model model) {
        model.addAttribute("ratings", catalogService.getAllRatings());
        return "ratings/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("textReview", new TextReview());
        model.addAttribute("audioReview", new AudioReview());
        model.addAttribute("readers", catalogService.getAllReaders());
        model.addAttribute("items", catalogService.getAllItems());
        return "ratings/create";
    }

    @GetMapping("/create/text")
    public String showCreateTextReviewForm(Model model) {
        model.addAttribute("textReview", new TextReview());
        model.addAttribute("readers", catalogService.getAllReaders());
        model.addAttribute("items", catalogService.getAllItems());
        return "ratings/create-text";
    }

    @GetMapping("/create/audio")
    public String showCreateAudioReviewForm(Model model) {
        model.addAttribute("audioReview", new AudioReview());
        model.addAttribute("readers", catalogService.getAllReaders());
        model.addAttribute("items", catalogService.getAllItems());
        return "ratings/create-audio";
    }

    @PostMapping("/create/text")
    public String createTextReview(@ModelAttribute TextReview textReview,
                                   @RequestParam Long readerId,
                                   @RequestParam Long itemId,
                                   RedirectAttributes redirectAttributes) {
        Reader reader = catalogService.findReaderById(readerId);
        LibraryItem item = catalogService.findItemById(itemId);

        textReview.setReader(reader);
        textReview.setItem(item);

        catalogService.saveRating(textReview);
        redirectAttributes.addFlashAttribute("successMessage", "Текстовая рецензия успешно добавлена!");
        return "redirect:/ratings";
    }

    @PostMapping("/create/audio")
    public String createAudioReview(@ModelAttribute AudioReview audioReview,
                                    @RequestParam Long readerId,
                                    @RequestParam Long itemId,
                                    RedirectAttributes redirectAttributes) {
        Reader reader = catalogService.findReaderById(readerId);
        LibraryItem item = catalogService.findItemById(itemId);

        audioReview.setReader(reader);
        audioReview.setItem(item);

        catalogService.saveRating(audioReview);
        redirectAttributes.addFlashAttribute("successMessage", "Аудио отзыв успешно добавлен!");
        return "redirect:/ratings";
    }

    @PostMapping("/delete/{id}")
    public String deleteRating(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        catalogService.deleteRating(id);
        redirectAttributes.addFlashAttribute("successMessage", "Оценка успешно удалена!");
        return "redirect:/ratings";
    }
}