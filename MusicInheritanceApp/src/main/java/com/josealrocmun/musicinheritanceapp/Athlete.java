/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josealrocmun.musicinheritanceapp;

/**
 * Class representing an Athlete, extending Person.
 * @author José Alberto Rocha Munguía
 */
public class Athlete extends Person {

    /**
     * Constructor for Athlete object
     * @param name Name of the Athlete
     * @param age Age of the Athlete
     * @param level Level of experience (1 = Beginner, 2 = Intermediate, 3 = Expert)
     */
    public Athlete(String name, int age, int level) {
        super(name, age, level);
    }

    public Athlete(String name, int level) {
        super(name, level);
    }

    /**
     * Returns the running level of an athlete.
     * @return Running capacity level (currentRunningLevel)
     * @see Person#runningLevel()
     */
    @Override
    public int runningLevel() {
        String name = getName();
        int level = getLevel();
        int currentRunningLevel = 0;

        if (level == 1) {
            currentRunningLevel = 3;
            System.out.println(name + ": You are young, but you need to develop your physical condition.");
        } else if (level == 2) {
            currentRunningLevel = 6;
            System.out.println(name + ": Keep improving your physical condition.");
        } else {
            currentRunningLevel = 9;
            System.out.println(name + ": Wow! You are an expert runner, you will surely win Olympic gold!");
        }
        return currentRunningLevel;
    }

    /**
     * Prints the athlete's sports level.
     */
    public void printSportsLevel() {
        String name = getName();
        int level = getLevel();
        
        if (level == 1) {
            System.out.println(name + ": You are an amateur athlete.");
        } else if (level == 2) {
            System.out.println(name + ": You are a national team member.");
        } else {
            System.out.println(name + ": Wow! You are an Olympic medalist.");
        }
    }
}
