
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Event;
import com.example.demo.entity.StudentRegistration;
import com.example.demo.repository.EventRepository;
import com.example.demo.repository.StudentRegistrationRepository;

@Controller
public class RegistrationPageController {

    private final EventRepository eventRepository;
    private final StudentRegistrationRepository registrationRepository;

    public RegistrationPageController(
            EventRepository eventRepository,
            StudentRegistrationRepository registrationRepository) {

        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {

        model.addAttribute("events", eventRepository.findAll());

        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String studentName,
            @RequestParam String studentEmail,
            @RequestParam Long eventId,
            Model model) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Event not found with ID: " + eventId));

        StudentRegistration registration = new StudentRegistration();

        registration.setStudentName(studentName);
        registration.setStudentEmail(studentEmail);
        registration.setEvent(event);

        registrationRepository.save(registration);

        model.addAttribute("studentName", studentName);
        model.addAttribute("eventName", event.getName());
        model.addAttribute("eventDate", event.getDate());
        model.addAttribute("eventVenue", event.getVenue());

        return "registration-success";
    }
}
