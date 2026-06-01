package oops.abstraction.interfaces.impl;

import oops.abstraction.interfaces.AnimalInterface;

public class AnimalInterfaceMain {
    public static void main(String[] args) {
        AnimalInterface testInterface = new AnimalInterfaceImpl();
        testInterface.sound();
        int age = AnimalInterface.AGE;
        System.out.println(age);

    }
}
