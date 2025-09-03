package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals =  new ArrayList<>();
        
        Owner peter = new Owner("Peter", 15, "Bonn");
        Owner max = new Owner("Max", 22, "Paris");
        Owner elsa = new Owner("Elsa", 10, "Hamburg");
        Owner tomas = new Owner("Tomas", 60, "Musterdorf");
        Owner sissi = new Owner("Sissi", 48, "New York");

        Species cats = new Species("cat", 120);
        Species dogs = new Species("dog", 450);
        Species birds = new Species("bird", 240);
        Species turtles = new Species("turtles", 15);
        Species elephants = new Species("elephant", 150000);
        Species horses = new Species("horse", 8000);

        Animal cat = new Animal(1, "Katze", cats, 4, peter);
        Animal dove = new Animal(2, "Taube", birds, 2, max);
        Animal hen = new Animal(7, "Huhn", birds, 3, tomas);
        Animal elephant = new Animal(3, "Elefant", elephants, 6, sissi);
        Animal turtle = new Animal(4, "Schildkroete", turtles, 1, elsa);
        Animal dog = new Animal(5, "Hund", dogs, 5, tomas);
        Animal dog2 = new Animal(6, "Hund", dogs, 3, peter);
        Animal horse = new Animal(8, "Pferd", horses, 7, tomas);
        Animal cat2 = new Animal(15, "Katze", cats, 4, sissi);
        Animal cat3 = new Animal(15, "Katze", cats, 4, sissi);

        animals.add(cat);
        animals.add(horse);
        animals.add(dog);
        animals.add(dog2);
        animals.add(elephant);
        animals.add(dove);
        animals.add(turtle);
        animals.add(cat2); 
        animals.add(hen);
        System.out.println("========================");
        animals.forEach(System.out::println);
        System.out.println("========================");

        System.out.println(cat.equals(cat2));
        System.out.println(dove);
        System.out.println(turtle.species());
        System.out.println(elephant.age());
        System.out.println(cat2.animal());
        System.out.println(cat2.equals(cat3));

        System.out.println("Feed norm for Hourse: " + horse.species().feedInGramPerDay() + " gram.");
        List<Animal> tomasAnimals = animals.stream().filter(animal -> animal.owner().name().equals(tomas.name())).toList();
        System.out.println("Tomas has " + tomasAnimals.size() + " animals.");
        tomasAnimals.forEach(animal -> System.out.println(animal.animal()));
    }
}