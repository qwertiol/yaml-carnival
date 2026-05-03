package com.mycompany.yamlpractice;

public class Dancer {
    private String name;
    private int age;
    private String style;
    private int experience;
    private String country;

    public Dancer() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getStyle() { return style; }
    public void setStyle(String style) { this.style = style; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public void dance() {
        System.out.println(name + " возраста " + age + " из " + country
                + " танцует!");
    }

    @Override
    public String toString() {
        return String.format("Имя: %s | Стиль: %s | Возраст: %d | Опыт: %d лет | Страна: %s",
                name, style, age, experience, country);
    }
}