package com.lifesim.engine;

import static org.junit.jupiter.api.Assertions.*;
import com.lifesim.model.Choice;
import org.junit.jupiter.api.Test;

import java.util.Locale;

public class GameEngineTest {
    @Test
    void gameOverWhenHealthReachesZero() {
        GameEngine gameEngine = new GameEngine();
        Choice lethalChoice =  new Choice("Risky Stunt", "It went badly.", -100, 0, 0, 0);

        gameEngine.applyChoice(lethalChoice);

        assertTrue(gameEngine.isGameOver());
        assertTrue(gameEngine.getEndingSummary().toLowerCase().contains("poor health"));
    }

    @Test
    void gameOverWhenAgeOverHundred() {
        GameEngine gameEngine = new GameEngine();
        for (int i = 0; i < 100; i++) {
            gameEngine.ageUp();
        }

        assertTrue(gameEngine.isGameOver());
        assertTrue(gameEngine.getEndingSummary().toLowerCase().contains("old age"));
    }

    @Test
    void HealthStaysBetweenZeroAndHundred() {
        GameEngine gameEngine = new GameEngine();

        gameEngine.getPlayer().addHealth(-500);
        assertEquals(0, gameEngine.getPlayer().getHealth());

        gameEngine.getPlayer().addHealth(+500);
        assertEquals(100, gameEngine.getPlayer().getHealth());
    }
}
