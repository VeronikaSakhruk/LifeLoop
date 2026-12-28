package com.lifesim.data;

import java.util.List;

import com.lifesim.model.Choice;
import com.lifesim.model.LifeEvent;

public class EventLibrary {
    private final List<LifeEvent> events;

    public EventLibrary() {
        events = List.of(
            new LifeEvent(
                "Stray Dog",
                "You found a stray dog on the street.",
                4,
                25,
                List.of(
                    new Choice(
                        "Pet it",
                        "It barked at you, and you got scared.",
                        -4,
                        -15,
                        0,
                        0
                    ),
                    new Choice(
                        "Throw some food at it",
                        "The dog ate the food and wiggled its tail at you.",
                        0,
                        +15,
                        +2,
                        0
                    ),
                    new Choice(
                        "Walk away",
                        "You walked away and never saw the dog again.",
                        0,
                        0,
                        0,
                        0
                    )
                ),
                true
            ),
            new LifeEvent(
                "School Party",
                "You were invited to a school party. Your friends ask if you're going.",
                12, 
                18,
                List.of(
                    new Choice(
                        "Agree and go",
                        "You went to the party and had fun with your friends.",
                        0,
                        +20,
                        0,
                        0
                    ),
                    new Choice(
                        "Stay at home and study",
                        "You stayed at home and improved your counting skills.",
                        0,
                        -5,
                        +5,
                        0
                    ),
                    new Choice(
                        "Ask parents for permission",
                        "You asked your parents for permission and they refused. You stayed at home and received photos of the party from your friends",
                        0,
                        -10,
                        0,
                        0
                    )
                ),
                true
            )
        );
    } 

    public List<LifeEvent> getEventsForAge(int age) {
        return events.stream().filter(event -> age >= event.minAge() && age <= event.maxAge()).toList();
    }
}
