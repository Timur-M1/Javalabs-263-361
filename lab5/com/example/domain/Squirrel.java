package com.example.domain;

public class Squirrel extends Animal implements Pet {

    private String name;

    public Squirrel() {
        super(4);
        this.name = "Белка";
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void play() {
        System.out.println(name + " играет с орешком");
    }

    @Override
    public void eat() {
        System.out.println(name + " ест орехи");
    }
}
