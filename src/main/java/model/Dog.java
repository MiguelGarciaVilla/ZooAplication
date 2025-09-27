package model;

public class Dog extends Animal {
    private int age;
    public Dog(String id, String name, String specie, int edad) {
        super(id, name, specie);
        this.age = edad;
    }

    public int getAge() {
        return age;
    }
    public void getAge(int age) {
        this.age = age;
    }

    public String makeSound(){
        return "Hola bebe como estas";
    }





}
