package model;

public class Cat extends Animal{
    private String color;

    public Cat(String id, String name, String specie, String color) {
        super(id, name, specie);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String makeSound(){
        return "Miau";
    }
}
