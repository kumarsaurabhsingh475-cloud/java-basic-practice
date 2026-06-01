package collections.headsup;

public class PersonMain {
    public static void main(String[] args) {
        Person person1 = new Person("Saurabh", 28);
        Person person2 = new Person("Saurabh", 28);
        Person person3 = new Person("Arvind", 27);
        System.out.println(person1.equals(person2));
        System.out.println(person1.hashCode());
        System.out.println(person2.hashCode());
    }
}
