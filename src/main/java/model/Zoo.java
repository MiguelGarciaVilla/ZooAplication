package model;

import java.util.ArrayList;
import java.util.Optional;

public class Zoo {
    private String nit;
    private String name;
    private String location;
    private ArrayList<Animal> animalList;


    public Zoo(String nit, String name, String location){
        this.nit = nit;
        this.name = name;
        this.location = location;
        animalList = new ArrayList<>();
    }


    public void setNit(String nit){
        this.nit = nit;
    }
    public String getNit(){
        return nit;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setLocation(String location){
        this.location = location;
    }
    public String getLocation(){
        return location;
    }
    public void setAnimalList(ArrayList<Animal> animalList){
        this.animalList = animalList;
    }
    public ArrayList<Animal> getAnimalList(){
        return animalList;
    }


    public String addAnimal(Animal animal){
        String result = "Error el animal ya esta registrado";
        if(searchAnimal(animal).isEmpty()){
            animalList.add(animal);
            result = "El animal ha sido registrado con exito";
        }

        return result;
    }
    public String deleteAnimal(Animal animal){
        String result = "Error el animal no esta registrado";
        if(searchAnimal(animal).isPresent()){
            animalList.remove(animal);
            result = "El animal ha sido eliminado con exito";
        }

        return result;
    }
    public String updateAnimal(Animal animal, Animal animalUpdated){
        String result = "Error el animal no esta registrado";
        if(searchAnimal(animal).isPresent()){
            animalList.remove(animal);
            animalList.add(animalUpdated);
            result = "El animal ha sido actualizado con exito";
        }
        return result;
    }
    public Optional<Animal> searchAnimal(Animal animal){
        return animalList.stream().filter(animal1 -> animal1.getId().equals(animal.getId())).findFirst();
    }

    public String makeSounds(){
        String result= "";
        for(Animal animal: animalList){
            result += animal.makeSound()+"\n";
        }
        return result;
    }

}
