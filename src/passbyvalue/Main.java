package passbyvalue;

class Pair {
    int a, b;
    Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }
}

public class Main {
    public static void main(String[] args) {
        Pair p = new Pair(10, 20);
        System.out.println("Before: " + p.a + ", " + p.b);
        swap(p);
        System.out.println("After: " + p.a + ", " + p.b);
    }

    public static void swap(Pair p) {
        int temp = p.a;
        p.a = p.b;
        p.b = temp;
    }
}