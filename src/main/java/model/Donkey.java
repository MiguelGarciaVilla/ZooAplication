package model;

public class Donkey extends Animal{
    private String heigth;

    public Donkey(String id, String name, String specie, String heigth) {
        super(id, name, specie);
        this.heigth = heigth;
    }

    public String getHeigth() {
        return heigth;
    }

    public void setHeigth(String heigth) {
        this.heigth = heigth;
    }

    public String makeSound(){
        return "Iaaa Iaaa";
    }
}
