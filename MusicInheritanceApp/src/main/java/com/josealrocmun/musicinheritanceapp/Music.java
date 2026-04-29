/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josealrocmun.musicinheritanceapp;

/**
 * Abstract class representing a Music genre or track.
 * Base for Kpop, Pop, Rock, and Jpop classes.
 * @author José Alberto Rocha Munguía
 */
public abstract class Music {
    
    private String name;
    private int beat;
    private int awards;

    // Full constructor
    public Music(String name, int beat, int awards) {
        super();
        this.name = name;
        this.beat = beat;
        this.awards = awards;
    }

    // Partial constructor (overloaded)
    public Music(String name, int awards) {
        super();
        this.name = name;
        this.awards = awards;
    }

    /**
     * Abstract method to calculate popularity based on genre logic.
     * @return Popularity level
     */
    public abstract int getPopularity();

    // Getters
    public String getName() {
        return name;
    }

    public int getBeat() {
        return beat;
    }

    public int getAwards() {
        return awards;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setBeat(int beat) {
        this.beat = beat;
    }

    public void setAwards(int awards) {
        this.awards = awards;
    }
}