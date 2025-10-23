package hamza.patient.net;

import hamza.patient.net.Class.Animal;
import hamza.patient.net.Class.Chat;
import hamza.patient.net.Class.Chien;
import hamza.patient.net.Interface.AnimalAble;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<AnimalAble> animalAbles=new ArrayList<>();
        Chat chat = new Chat();

        Animal animal= new Animal(new Chat());
        Animal animal2= new Animal(new Chien());
        if(chat instanceof  AnimalAble ){

        }
        animalAbles.add(new Chat());
    }
}