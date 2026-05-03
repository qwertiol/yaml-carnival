package com.mycompany.yamlpractice;

import java.util.ArrayList;
import java.util.List;

public class Carnival {
    private List<Dancer> dancers;

    public Carnival() {
        dancers = new ArrayList<>();
    }

    public void addDancer(Dancer dancer) {
        dancers.add(dancer);
    }

    public void dance() {
        for (Dancer d : dancers) {
            d.dance();
        }
        System.out.println("Все танцуют!");
    }
}