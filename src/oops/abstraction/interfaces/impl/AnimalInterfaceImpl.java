package oops.abstraction.interfaces.impl;

import oops.abstraction.interfaces.AnimalInterface;

public class AnimalInterfaceImpl implements AnimalInterface {
    @Override
    public void sound() {
        System.out.println("Sounding like an animal.");
    }
}
