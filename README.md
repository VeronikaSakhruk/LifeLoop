# LifeLoop
A console-based life simulation game built with **Java 25** and **Maven**. Age up year by year, face random age-based events, and make choices that shape your stats.

## Current Features (v2.0.0)
- Random starting stats (`Health`, `Happiness`, `Smarts`, `Looks`) clamped between `0` and `100`
- Age-gated life events with multiple choices and stat trade-offs
- Repeatable and one-time life events
- Game-over conditions (health reaching 0 or age 100) with ending summaries
- Event chance pacing set to 20%
- JUnit 5 unit tests for game-over conditions and stat clamping
- Dynamic event loading from src/main/resources/events.json using Jackson

## Planned Next
- More events across all life stages

## Requirements
- Java 25 (Temurin / OpenJDK)
- Maven
- Jackson

## How to Run
```bash
mvn compile exec:java -Dexec.mainClass="com.lifesim.Main"