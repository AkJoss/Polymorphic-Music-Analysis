/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josealrocmun.musicinheritanceapp;

/**
 * Class representing K-pop music, extending the Music base class.
 * @author José Alberto Rocha Munguía
 */
public class Kpop extends Music {

    public Kpop(String name, int beat, int awards) {
        super(name, beat, awards);
    }

    public Kpop(String name, int awards) {
        super(name, awards);
    }

    /**
     * Overrides the popularity calculation based on awards.
     * @return The award count as the popularity metric.
     */
    @Override
    public int getPopularity() {
        String name = getName();
        int awards = getAwards();
        int popularityScore = 0;

        if (awards == 1) {
            popularityScore = 7;
            System.out.println(name + ": This group is popular in Korea but not yet abroad.");
        } else if (awards == 2) {
            popularityScore = 3;
            System.out.println(name + ": This group is popular in Korea, but has lower international reach.");
        } else {
            popularityScore = 1;
            System.out.println(name + ": This group has low local popularity but is very famous internationally.");
        }
        
        return awards; // Following your logic of returning PremiosLocal
    }

    /**
     * Prints the group's current progress/development status.
     */
    public void printDevelopment() {
        String name = getName();
        int awards = getAwards();

        if (awards == 1) {
            System.out.println(name + ": Keep going!");
        } else if (awards == 2) {
            System.out.println(name + ": You can keep winning more awards!");
        } else {
            System.out.println(name + ": Wow! You are a legendary group.");
        }
    }
}