package com.lifesim.engine;

import java.util.List;
import java.util.Optional;

import com.lifesim.data.EventLibrary;
import com.lifesim.model.Choice;
import com.lifesim.model.LifeEvent;
import com.lifesim.model.Player;

public class GameEngine {
    private Player player;
    private EventLibrary eventLibrary;

    public GameEngine() {
        player = new Player();
        eventLibrary = new EventLibrary();
    }

    public Player getPlayer() {
        return this.player;
    }

    public Optional<LifeEvent> pickEventForCurrentAge() {
        List<LifeEvent> availableEvents = eventLibrary.getEventsForAge(player.getAge());

        if(availableEvents.isEmpty()) {
            return Optional.empty();
        }

        int randomIndex = (int)(Math.random() * availableEvents.size());
        return Optional.of(availableEvents.get(randomIndex));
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
}
