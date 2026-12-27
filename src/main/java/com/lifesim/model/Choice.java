package com.lifesim.model;

public record Choice(
    String text,
    String outcomeText,
    int healthChange,
    int happinessChange,
    int smartsChange,
    int looksChange
) {}
