#LifeLoop

A console-based life simulation game built with **Java 25** and **Maven**. Age up year by year, face random age-based events, and make choices that shape your stats.

## Current Features (v1)
- Random starting stats (`Health`, `Happiness`, `Smarts`, `Looks`) clamped between `0` and `100`
- Age-gated life events with multiple choices and stat trade-offs
- Tracks seen events so they don't repeat every year

## Requirements
- Java 25 (Temurin / OpenJDK)
- Maven

## How to Run
```bash
mvn compile exec:java -Dexec.mainClass="com.lifesim.Main"