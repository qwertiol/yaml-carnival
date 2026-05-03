package com.mycompany.yamlpractice;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Да начнется карнавал!");
        System.out.println("Наши участники:");

        List<Dancer> dancersList = YamlReader.readDancers();

        if (dancersList.isEmpty()) {
            System.out.println("Не удалось загрузить танцоров! Программа завершена.");
            return;
        }

        for (Dancer dancer : dancersList) {
            System.out.println(dancer);
        }

        Carnival carnaval = new Carnival();
        for (Dancer dancer : dancersList) {
            carnaval.addDancer(dancer);
        }

        carnaval.dance();
        System.out.println("Карнавал окончен!");
    }
}