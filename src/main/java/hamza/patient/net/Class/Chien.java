package hamza.patient.net.Class;

import hamza.patient.net.Interface.AnimalAble;
import hamza.patient.net.Interface.Moveable;

public class Chien implements AnimalAble, Moveable {
    @Override
    public void manger() {
        System.out.println("chien mange ");
    }

    @Override
    public void move() {
        System.out.println("Chien move");
    }
}
