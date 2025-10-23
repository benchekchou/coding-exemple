package hamza.patient.net.Class;

import hamza.patient.net.Interface.AnimalAble;
import hamza.patient.net.Interface.Moveable;

public class Chat extends  Animal2 implements AnimalAble, Moveable {
    @Override
    public void manger() {
        System.out.println("chat mange");
    }

    @Override
    public void move() {

        System.out.println("Chat move");

    }

    public String move(String a) {


        System.out.println("Chat move");
         return a;
    }

    @Override
    public void eat() {

    }

}
