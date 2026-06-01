package oops.abstraction.abstract_classes;

abstract class Animal {

    int age; // state

    void eat() { }      // concrete
    abstract void sound(); // abstract

    Animal() {
        System.out.println("Animal constructor");
    }
}

class Dog extends Animal {

    @Override
    void sound() {

    }

    Dog() {
        System.out.println("Dog constructor");
    }
}