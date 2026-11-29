
package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Event;
import com.example.demo.entity.StudentRegistration;
import com.example.demo.repository.EventRepository;
import com.example.demo.repository.StudentRegistrationRepository;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final StudentRegistrationRepository registrationRepository;
    private final EventRepository eventRepository;

    public RegistrationController(
            StudentRegistrationRepository registrationRepository,
            EventRepository eventRepository) {

        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
    }

    @PostMapping
    public StudentRegistration registerStudent(
            @RequestBody StudentRegistration registration) {

        Long eventId = registration.getEvent().getId();

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with id: " + eventId));

        registration.setEvent(event);

        return registrationRepository.save(registration);
    }

    @GetMapping
    public List<StudentRegistration> getAllRegistrations() {
        return registrationRepository.findAll();
    }
}
