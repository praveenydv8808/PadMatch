package com.padMatch.PadMatch.controller;

import com.padMatch.PadMatch.dto.request.WorkRequest;
import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import com.padMatch.PadMatch.exception.FlatmateNotFoundException;
import com.padMatch.PadMatch.exception.InvalidWorkOperationException;
import com.padMatch.PadMatch.exception.WorkNotFoundException;
import com.padMatch.PadMatch.service.FlatmateService;
import com.padMatch.PadMatch.service.WorkService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/works")
public class WorkViewController {

    private final WorkService workService;
    private final FlatmateService flatmateService;

    public WorkViewController(WorkService workService, FlatmateService flatmateService) {
        this.workService = workService;
        this.flatmateService = flatmateService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) WorkStatus status,
                       @RequestParam(required = false) Long flatmateId,
                       Model model) {
        model.addAttribute("works", workService.getWorks(status, null, flatmateId));
        model.addAttribute("flatmates", flatmateService.getAllFlatmates());
        model.addAttribute("statuses", WorkStatus.values());
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedFlatmateId", flatmateId);
        return "works";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("workRequest", new WorkRequest());
        model.addAttribute("types", WorkType.values());
        return "add-work";
    }

    @PostMapping
    public String addWork(@Valid @ModelAttribute("workRequest") WorkRequest request,
                          BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("types", WorkType.values());
            return "add-work";
        }
        workService.addWork(request);
        ra.addFlashAttribute("success", "Work added");
        return "redirect:/works";
    }

    @PostMapping("/{id}/assign")
    public String assign(@PathVariable Long id, @RequestParam Long flatmateId, RedirectAttributes ra) {
        try {
            workService.assignWork(id, flatmateId);
            ra.addFlashAttribute("success", "Work assigned");
        } catch (WorkNotFoundException | FlatmateNotFoundException | InvalidWorkOperationException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/works";
    }

    @PostMapping("/{id}/complete")
    public String complete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            workService.completeWork(id);
            ra.addFlashAttribute("success", "Work marked as done");
        } catch (WorkNotFoundException | InvalidWorkOperationException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/works";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            workService.deleteWork(id);
            ra.addFlashAttribute("success", "Work deleted");
        } catch (WorkNotFoundException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/works";
    }
}