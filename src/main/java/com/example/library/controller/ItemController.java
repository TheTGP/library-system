package com.example.library.controller;

import com.example.library.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/items")
public class ItemController {

    private final CatalogService catalogService;

    public ItemController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public String listAllItems(Model model) {
        model.addAttribute("items", catalogService.getAllItems());
        return "items/list";
    }
}