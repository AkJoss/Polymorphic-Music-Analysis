/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josealrocmun.musicinheritanceapp;

/**
 * Abstract class representing a Person.
 * Base for Engineer and Athlete classes.
 * @author José Alberto Rocha Munguía
 */
public abstract class Person {
    
    private String name;
    private int age;
    private int level;
    
    // Full constructor
    public Person (String name, int age, int level){
        super();
        this.name = name;
        this.age = age;
        this.level = level;
    }
    
    // Partial constructor (overloaded)
    public Person (String name, int level){
        super();
        this.name = name;
        this.level = level;
    }
    
    // Abstract method to be implemented by subclasses
    public abstract int runningLevel();

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getLevel() {
        return level;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    public void setLevel(int level){
        this.level = level;
    }
}
