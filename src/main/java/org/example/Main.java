package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

        System.out.println("Feed norm for Hours: " + horse.species().feedInGramPerDay() + " gram.");
        List<Animal> tomasAnimals = animals.stream().filter(animal -> animal.owner().name().equals(tomas.name())).toList();
        System.out.println("Tomas has " + tomasAnimals.size() + " animals.");
        tomasAnimals.forEach(animal -> System.out.println(animal.animal()));

        System.out.println();
        System.out.println("==============================");
        System.out.println("|     Theme: BankService      |");
        System.out.println("==============================");

        BankService bankService = new BankService();
        Client client1 = new Client("Peter", "Hase", 1);
        Client client2 = new Client("Max", "Fox", 2);

        String accountNumberOfClient1 = bankService.openAccount(client1);
        String accountNumberOfClient2 = bankService.openAccount(client2);

       Account accountOfClient1 = bankService.accounts.stream()
               .filter(account -> account.getAccountNumber().equals(accountNumberOfClient1)).findFirst().get();
       Account accountOfClient2 = bankService.accounts.stream()
               .filter(account -> account.getAccountNumber().equals(accountNumberOfClient2)).findFirst().get();

        accountOfClient1.setBalance(new BigDecimal("1234.57"));
        accountOfClient2.setBalance(new BigDecimal("12.33"));

        System.out.println(accountOfClient1);
        System.out.println(accountOfClient2);

        bankService.transferMoney(accountNumberOfClient1, accountNumberOfClient2, new BigDecimal("100.57"));
        System.out.println(">>> Updated info:");
        System.out.println(accountOfClient1);
        System.out.println(accountOfClient2);

        BigDecimal moneyToTransfer = BigDecimal.valueOf(100.57 / 2).setScale(2, RoundingMode.HALF_UP);
        bankService.transferMoney(accountNumberOfClient1, accountNumberOfClient2, moneyToTransfer);

        System.out.println(">>> Money to transfer: " + moneyToTransfer);
        System.out.println(accountOfClient1);
        System.out.println(accountOfClient2);


    }
}