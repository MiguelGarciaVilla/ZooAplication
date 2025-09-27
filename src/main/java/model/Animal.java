package model;

public class Animal {
    private String id;
    private String name;
    private String specie;


    public Animal(String id, String name, String specie) {
        this.id = id;
        this.name = name;
        this.specie = specie;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public String makeSound(){
        return "Grrrr";
    }





}
