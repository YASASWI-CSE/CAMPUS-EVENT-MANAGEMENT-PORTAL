
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Event;
import com.example.demo.repository.EventRepository;

@Controller
public class AdminController {

    private final EventRepository eventRepository;

    public AdminController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @GetMapping("/admin/events/new")
    public String showAddEventPage() {
        return "add-event";
    }

    @PostMapping("/admin/events/new")
    public String addEvent(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String date,
            @RequestParam String venue,
            RedirectAttributes redirectAttributes) {

        Event event = new Event(name, description, date, venue);
        eventRepository.save(event);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Your new event has been created successfully!");

        return "redirect:/admin/events/new";
    }
}
