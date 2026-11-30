package com.padMatch.PadMatch.controller;

import com.padMatch.PadMatch.dto.request.FlatmateRequest;
import com.padMatch.PadMatch.exception.FlatmateAlreadyExistException;
import com.padMatch.PadMatch.service.FlatmateService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FlatmateViewController {

    private final FlatmateService flatmateService;

    public FlatmateViewController(FlatmateService flatmateService) {
        this.flatmateService = flatmateService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/flatmates")
    public String viewFlatmates(Model model) {
        model.addAttribute("flatmates", flatmateService.getAllFlatmates());
        return "flatmates";
    }

    @GetMapping("/flatmates/new")
    public String showAddForm(Model model) {
        model.addAttribute("flatmateRequest", new FlatmateRequest());
        return "add-flatmate";
    }

    @PostMapping("/flatmates")
    public String addFlatmate(@Valid @ModelAttribute("flatmateRequest") FlatmateRequest request,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "add-flatmate";
        }
        try {
            flatmateService.addFlatmate(request);
        } catch (FlatmateAlreadyExistException ex) {
            result.rejectValue("email", "duplicate", ex.getMessage());
            return "add-flatmate";
        }
        redirectAttributes.addFlashAttribute("success", "Flatmate added successfully");
        return "redirect:/flatmates";
    }
}