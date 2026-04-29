/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josealrocmun.musicinheritanceapp;

/**
 * Class representing an Engineer, extending Person.
 * @author José Alberto Rocha Munguía
 */
public class Engineer extends Person {

    /**
     * Constructor for Engineer object
     * @param name Name of the Engineer
     * @param age Age of the Engineer
     * @param level Level of expertise (1 = Junior, 2 = Senior, 3 = Leader)
     */
    public Engineer(String name, int age, int level){
        super(name, age, level);
    }
    
    public Engineer(String name, int level){
        super(name, level);
    }

    /**
     * Calculates the running level based on professional seniority.
     * @return Running capacity level
     * @see Person#runningLevel()
     */
    @Override
    public int runningLevel() {
        String name = getName();
        int level = getLevel();
        int currentRunningLevel = 0;
        
        if (level == 1){
            currentRunningLevel = 7;
            System.out.println(name + ": You are young and in good physical condition.");
        } else if (level == 2){
            currentRunningLevel = 3;
            System.out.println(name + ": You are a Senior now, but please don't neglect your physical condition.");
        } else {
            currentRunningLevel = 1;
            System.out.println(name + ": You are a Leader, but you need to focus more on your physical condition.");
        }
        return currentRunningLevel;
    }
    
    /**
     * Prints the professional development status.
     */
    public void printDevelopment(){
        String name = getName();
        int level = getLevel();
        
        if (level == 1){
            System.out.println(name + ": You are a Junior Developer.");
        } else if (level == 2){
            System.out.println(name + ": You are a Senior Developer.");
        } else {
            System.out.println(name + ": Wow! You are a semi-god.");
        }
    }
}