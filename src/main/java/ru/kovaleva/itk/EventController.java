package ru.kovaleva.itk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1")
public class EventController {

    @GetMapping("/event")
    public EventResponse getEvent() {
        LocalDateTime now = LocalDateTime.now();
        return new EventResponse(now);
    }
}
