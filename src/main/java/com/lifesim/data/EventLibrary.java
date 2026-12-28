package com.lifesim.data;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lifesim.model.LifeEvent;

public class EventLibrary {
    private final List<LifeEvent> events;

    public EventLibrary() {
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream inputStream = getClass().getResourceAsStream("/events.json")) {
            if (inputStream == null) {
                throw new RuntimeException("Could not find events.json in resources folder.");
            }
            this.events = mapper.readValue(inputStream, new TypeReference<List<LifeEvent>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to load events from events.json", e);
        }
    }

    public List<LifeEvent> getEventsForAge(int age) {
        return events.stream()
                .filter(event -> age >= event.minAge() && age <= event.maxAge())
                .toList();
    }
}