package app;

import model.*;

public class App {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("1092459065", "Ukumari", "Calle 2");
        Dog dog = new Dog("0001", "Pedro", "Perro", 6);
        Cat cat = new Cat("0002", "Negro", "Persa", "Negro");
        Cow cow = new Cow("0003", "Lola", "Vaca", 160);
        Wolf wolf= new Wolf("0004", "Juan", "Lobo", "Bosque");
        Donkey donkey= new  Donkey("0005", "Burro", "Burro", "1.2");
        zoo.addAnimal(dog);
        zoo.addAnimal(cat);
        zoo.addAnimal(cow);
        zoo.addAnimal(wolf);
        zoo.addAnimal(donkey);

        System.out.println(zoo.makeSounds());

    }
}
