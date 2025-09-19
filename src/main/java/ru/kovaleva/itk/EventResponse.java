package ru.kovaleva.itk;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class EventResponse {

    @JsonFormat(
            shape = JsonFormat.Shape.STRING,
            pattern = "yyyy:MM:dd--:HH:mm:ss:SSS",
            locale = "ru-RU"
    )
    private LocalDateTime eventTime;

    public EventResponse(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }
}
