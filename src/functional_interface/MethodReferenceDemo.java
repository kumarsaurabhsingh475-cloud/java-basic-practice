package functional_interface;

public class MethodReferenceDemo {

    public static void main(String[] args) {
        Test test = new Test();
        MyFunctionalInterface myFunctionalInterface = test::testImplementation;
        myFunctionalInterface.something();
    }

}