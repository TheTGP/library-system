package com.example.library.controller;

import com.example.library.model.Audiobook;
import com.example.library.service.AudiobookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/audiobooks")
public class AudiobookController {

    private final AudiobookService audiobookService;

    public AudiobookController(AudiobookService audiobookService) {
        this.audiobookService = audiobookService;
    }

    @GetMapping
    public String listAudiobooks(Model model,
                                 @RequestParam(required = false) String search,
                                 @RequestParam(required = false) String language) {
        List<Audiobook> audiobooks;

        if (search != null && !search.isEmpty()) {
            audiobooks = audiobookService.searchByNarrator(search);
        } else if (language != null && !language.isEmpty()) {
            audiobooks = audiobookService.findByLanguage(language);
        } else {
            audiobooks = audiobookService.getAllAudiobooks();
        }

        model.addAttribute("audiobooks", audiobooks);
        return "audiobooks/list";
    }

    @GetMapping("/{id}")
    public String viewAudiobook(@PathVariable Long id, Model model) {
        Audiobook audiobook = audiobookService.getAudiobookById(id);
        model.addAttribute("audiobook", audiobook);
        return "audiobooks/detail";
    }

    @GetMapping("/create")
    public String createAudiobookForm(Model model) {
        model.addAttribute("audiobook", new Audiobook());
        return "audiobooks/create";
    }

    @PostMapping("/create")
    public String createAudiobook(@ModelAttribute Audiobook audiobook,
                                  RedirectAttributes redirectAttributes) {
        audiobookService.saveAudiobook(audiobook);
        redirectAttributes.addFlashAttribute("success", "Аудиокнига успешно добавлена!");
        return "redirect:/audiobooks";
    }

    @GetMapping("/edit/{id}")
    public String editAudiobookForm(@PathVariable Long id, Model model) {
        Audiobook audiobook = audiobookService.getAudiobookById(id);
        model.addAttribute("audiobook", audiobook);
        return "audiobooks/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateAudiobook(@PathVariable Long id,
                                  @ModelAttribute Audiobook audiobook,
                                  RedirectAttributes redirectAttributes) {
        audiobook.setId(id);
        audiobookService.saveAudiobook(audiobook);
        redirectAttributes.addFlashAttribute("success", "Аудиокнига успешно обновлена!");
        return "redirect:/audiobooks";
    }

    @GetMapping("/delete/{id}")
    public String deleteAudiobook(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        audiobookService.deleteAudiobook(id);
        redirectAttributes.addFlashAttribute("success", "Аудиокнига успешно удалена!");
        return "redirect:/audiobooks";
    }
}