package com.example.library.controller;

import com.example.library.model.TextReview;
import com.example.library.service.TextReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/text-reviews")
public class TextReviewController {

    private final TextReviewService textReviewService;

    public TextReviewController(TextReviewService textReviewService) {
        this.textReviewService = textReviewService;
    }

    @GetMapping
    public String listTextReviews(Model model) {
        List<TextReview> textReviews = textReviewService.getAllTextReviews();
        model.addAttribute("textReviews", textReviews);
        return "text-reviews/list";
    }

    @GetMapping("/create")
    public String createTextReviewForm(Model model) {
        model.addAttribute("textReview", new TextReview());
        return "text-reviews/create";
    }

    // ПУНКТ 7: POST для добавления
    @PostMapping("/create")
    public String createTextReview(@ModelAttribute TextReview textReview,
                                   RedirectAttributes redirectAttributes) {
        textReviewService.saveTextReview(textReview);
        redirectAttributes.addFlashAttribute("success", "Текстовый отзыв успешно добавлен!");
        return "redirect:/text-reviews";
    }

    @GetMapping("/edit/{id}")
    public String editTextReviewForm(@PathVariable Long id, Model model) {
        TextReview textReview = textReviewService.getTextReviewById(id);
        model.addAttribute("textReview", textReview);
        return "text-reviews/edit";
    }

    // ПУНКТ 7: POST для редактирования
    @PostMapping("/edit/{id}")
    public String updateTextReview(@PathVariable Long id,
                                   @ModelAttribute TextReview textReview,
                                   RedirectAttributes redirectAttributes) {
        textReview.setId(id);
        textReviewService.saveTextReview(textReview);
        redirectAttributes.addFlashAttribute("success", "Текстовый отзыв успешно обновлен!");
        return "redirect:/text-reviews";
    }

    // ПУНКТ 7: Удаление
    @GetMapping("/delete/{id}")
    public String deleteTextReview(@PathVariable Long id,
                                   RedirectAttributes redirectAttributes) {
        textReviewService.deleteTextReview(id);
        redirectAttributes.addFlashAttribute("success", "Текстовый отзыв успешно удален!");
        return "redirect:/text-reviews";
    }
}