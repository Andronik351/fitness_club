package com.example.fitness.entity; 

public class FitnessClass extends BaseEntity {
    public enum Level { BEGINNER, INTERMEDIATE, ADVANCED }
    private String name, description;
    private Level level;
    public FitnessClass(String name, String description, Level level) { update(name, description, level); }
    public void update(String name, String description, Level level) {
        this.name = name; this.description = description; this.level = level;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Level getLevel() { return level; }
}
