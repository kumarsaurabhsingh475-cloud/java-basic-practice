package oops.abstraction.interfaces.impl;

import oops.abstraction.interfaces.TestInterface;

public class TestInterfaceImpl {
    public static void main(String[] args) {
        String s = TestInterface.printStaticMessage("Hello how are you ?");
        System.out.println(s);
        TestInterface testInterface  = (String message) -> System.out.println("This is the abstract method in the interface." + message);
        testInterface.printAbstractMethod("I am Saurabh." + s);
        String gopal = testInterface.greet("Gopal");
        System.out.println(gopal);
    }
}
