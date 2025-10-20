package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Family Tree Application");

        // Maak enkele personen aan
        Person john = new Person("John", "Doe", 40, "male");
        Person jane = new Person("Jane", "Marie", "Doe", 38, "female");
        Person alice = new Person("Alice", "Doe", 10, "female");

        // Voeg ouders toe
        alice.addParents(jane, john);

        // Maak een huisdier
        Pet max = new Pet("Max", 3, "Dog");
        john.addPet(max);

        // Toon informatie
        System.out.println("Person: " + john.getName() + " " + john.getLastName());
        System.out.println("Age: " + john.getAge());
        System.out.println("Children: " + john.getChildren().size());
        System.out.println("Pets: " + john.getPets().size());

        System.out.println("Child: " + alice.getName() + ", Mother: " +
                (alice.getMother() != null ? alice.getMother().getName() : "None"));
    }
}