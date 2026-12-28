package com.lifesim.engine;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.lifesim.data.EventLibrary;
import com.lifesim.model.Choice;
import com.lifesim.model.LifeEvent;
import com.lifesim.model.Player;

public class GameEngine {
    private Player player;
    private EventLibrary eventLibrary;
    private final Set<String> seenEvents = new HashSet<>();
    private static final double EVENT_CHANCE = 0.3;

    public GameEngine() {
        player = new Player();
        eventLibrary = new EventLibrary();
    }

    public Player getPlayer() {
        return this.player;
    }

    public Optional<LifeEvent> pickEventForCurrentAge() {
        List<LifeEvent> availableEvents = eventLibrary.getEventsForAge(player.getAge())
                .stream()
                .filter(event -> !seenEvents.contains(event.title()))
                .toList();

        if(availableEvents.isEmpty()) {
            return Optional.empty();
        }

        List<LifeEvent> mandatoryEvents = availableEvents.stream()
                .filter(LifeEvent::mandatory)
                .toList();

        if (!mandatoryEvents.isEmpty()) {
            LifeEvent mandatoryEvent = mandatoryEvents.get(0);
            if (!mandatoryEvent.repeatable()) {
                seenEvents.add(mandatoryEvent.title());
            }
            return Optional.of(mandatoryEvent);
        }

        if (Math.random() > EVENT_CHANCE) {
            return Optional.empty();
        }

        int randomIndex = (int) (Math.random() * availableEvents.size());
        LifeEvent chosenEvent = availableEvents.get(randomIndex);

        if (!chosenEvent.repeatable()) {
            seenEvents.add(chosenEvent.title());
        }

        return Optional.of(chosenEvent);
    }

    public void applyChoice(Choice choice) {
        player.addHealth(choice.healthChange());
        player.addHappiness(choice.happinessChange());
        player.addSmarts(choice.smartsChange());
        player.addLooks(choice.looksChange());
    }

    public void ageUp() {
        player.ageUp();
    }

    public boolean isGameOver() {
        return player.getHealth() <= 0 || player.getAge() >= 100;
    }

    public String getEndingSummary() {
        if (player.getHealth() <= 0) {
            return "You passed away due to poor health at the age of " + player.getAge() + ".";
        } else if (player.getAge() == 100) {
            return "You lived a peaceful life and died out of old age.";
        } else {
            return "";
        }
    }
}
