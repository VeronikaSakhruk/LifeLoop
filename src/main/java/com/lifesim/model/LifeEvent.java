package com.lifesim.model;

import java.util.List;

public record LifeEvent(
    String title,
    String description,
    int minAge,
    int maxAge,
    boolean repeatable,
    boolean mandatory,
    List<Choice> choices
) {}
