package com.example.library.controller;

import com.example.library.model.AudioReview;
import com.example.library.service.AudioReviewService;
import com.example.library.service.LibraryItemService;
import com.example.library.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/audio-reviews")
public class AudioReviewController {

    private final AudioReviewService audioReviewService;
    private final LibraryItemService libraryItemService;
    private final ReaderService readerService;

    public AudioReviewController(AudioReviewService audioReviewService,
                                 LibraryItemService libraryItemService,
                                 ReaderService readerService) {
        this.audioReviewService = audioReviewService;
        this.libraryItemService = libraryItemService;
        this.readerService = readerService;
    }

    @GetMapping
    public String listAudioReviews(Model model) {
        List<AudioReview> audioReviews = audioReviewService.getAllAudioReviews();
        model.addAttribute("audioReviews", audioReviews);
        return "audio-reviews/list";
    }

    @GetMapping("/item/{itemId}")
    public String listReviewsByItem(@PathVariable Long itemId, Model model) {
        List<AudioReview> audioReviews = audioReviewService.getReviewsByItemId(itemId);
        Double averageSoundQuality = audioReviewService.getAverageSoundQualityByItem(itemId);
        Double overallScore = audioReviewService.getOverallAverageScoreByItem(itemId);

        model.addAttribute("audioReviews", audioReviews);
        model.addAttribute("item", libraryItemService.getItemById(itemId));
        model.addAttribute("averageSoundQuality", averageSoundQuality);
        model.addAttribute("overallScore", overallScore);

        return "audio-reviews/list-by-item";
    }

    @GetMapping("/reader/{readerId}")
    public String listReviewsByReader(@PathVariable Long readerId, Model model) {
        List<AudioReview> audioReviews = audioReviewService.getReviewsByReaderId(readerId);
        model.addAttribute("audioReviews", audioReviews);
        model.addAttribute("reader", readerService.getReaderById(readerId));
        return "audio-reviews/list-by-reader";
    }

    @GetMapping("/{id}")
    public String viewAudioReview(@PathVariable Long id, Model model) {
        AudioReview audioReview = audioReviewService.getAudioReviewById(id);
        model.addAttribute("audioReview", audioReview);
        return "audio-reviews/detail";
    }

    @GetMapping("/create")
    public String createAudioReviewForm(@RequestParam(required = false) Long itemId,
                                        @RequestParam(required = false) Long readerId,
                                        Model model) {
        AudioReview audioReview = new AudioReview();

        if (itemId != null) {
            audioReview.setItem(libraryItemService.getItemById(itemId));
        }
        if (readerId != null) {
            audioReview.setReader(readerService.getReaderById(readerId));
        }

        model.addAttribute("audioReview", audioReview);
        model.addAttribute("items", libraryItemService.getAllItems());
        model.addAttribute("readers", readerService.getAllReaders());

        return "audio-reviews/create";
    }

    @PostMapping("/create")
    public String createAudioReview(@ModelAttribute AudioReview audioReview,
                                    @RequestParam Long itemId,
                                    @RequestParam Long readerId,
                                    RedirectAttributes redirectAttributes) {
        audioReviewService.saveAudioReview(audioReview, itemId, readerId);
        redirectAttributes.addFlashAttribute("success", "Аудиоотзыв успешно добавлен!");
        return "redirect:/audio-reviews";
    }

    @GetMapping("/edit/{id}")
    public String editAudioReviewForm(@PathVariable Long id, Model model) {
        AudioReview audioReview = audioReviewService.getAudioReviewById(id);
        model.addAttribute("audioReview", audioReview);
        model.addAttribute("items", libraryItemService.getAllItems());
        model.addAttribute("readers", readerService.getAllReaders());
        return "audio-reviews/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateAudioReview(@PathVariable Long id,
                                    @ModelAttribute AudioReview audioReview,
                                    @RequestParam Long itemId,
                                    @RequestParam Long readerId,
                                    RedirectAttributes redirectAttributes) {
        // Используем отдельный метод для обновления
        audioReviewService.saveAudioReview(audioReview, itemId, readerId);
        redirectAttributes.addFlashAttribute("success", "Аудиоотзыв успешно обновлен!");
        return "redirect:/audio-reviews/" + id;
    }

    @GetMapping("/delete/{id}")
    public String deleteAudioReview(@PathVariable Long id,
                                    RedirectAttributes redirectAttributes) {
        audioReviewService.deleteAudioReview(id);
        redirectAttributes.addFlashAttribute("success", "Аудиоотзыв успешно удален!");
        return "redirect:/audio-reviews";
    }
}