package model;

public class Cow extends Animal{
    private double weight;

    public Cow(String id, String name, String specie, double weight) {
        super(id, name, specie);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String makeSound(){
        return "Muuu";
    }
}
