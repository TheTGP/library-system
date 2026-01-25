package com.example.library.controller;

import com.example.library.model.DVD;
import com.example.library.service.DVDService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/dvds")
public class DVDController {

    private final DVDService dvdService;

    public DVDController(DVDService dvdService) {
        this.dvdService = dvdService;
    }

    // ПУНКТ 5: Просмотр
    @GetMapping
    public String listDVDs(Model model) {
        List<DVD> dvds = dvdService.getAllDVDs();
        model.addAttribute("dvds", dvds);
        return "dvds/list";
    }

    // ПУНКТ 6: Форма добавления
    @GetMapping("/create")
    public String createDVDForm(Model model) {
        model.addAttribute("dvd", new DVD());
        return "dvds/create";
    }

    // ПУНКТ 7: POST для добавления
    @PostMapping("/create")
    public String createDVD(@ModelAttribute DVD dvd,
                            RedirectAttributes redirectAttributes) {
        dvdService.saveDVD(dvd);
        redirectAttributes.addFlashAttribute("success", "DVD успешно добавлен!");
        return "redirect:/dvds";
    }

    // ПУНКТ 6: Форма редактирования
    @GetMapping("/edit/{id}")
    public String editDVDForm(@PathVariable Long id, Model model) {
        DVD dvd = dvdService.getDVDById(id);
        model.addAttribute("dvd", dvd);
        return "dvds/edit";
    }

    // ПУНКТ 7: POST для редактирования
    @PostMapping("/edit/{id}")
    public String updateDVD(@PathVariable Long id,
                            @ModelAttribute DVD dvd,
                            RedirectAttributes redirectAttributes) {
        dvd.setId(id);
        dvdService.saveDVD(dvd);
        redirectAttributes.addFlashAttribute("success", "DVD успешно обновлен!");
        return "redirect:/dvds";
    }

    // ПУНКТ 7: Удаление
    @GetMapping("/delete/{id}")
    public String deleteDVD(@PathVariable Long id,
                            RedirectAttributes redirectAttributes) {
        dvdService.deleteDVD(id);
        redirectAttributes.addFlashAttribute("success", "DVD успешно удален!");
        return "redirect:/dvds";
    }
}