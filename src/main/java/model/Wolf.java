package model;

public class Wolf extends Animal{
    private String habitat;

    public Wolf(String id, String name, String specie, String habitat) {
        super(id, name, specie);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String makeSound(){
        return "Auuuu";
    }
}
