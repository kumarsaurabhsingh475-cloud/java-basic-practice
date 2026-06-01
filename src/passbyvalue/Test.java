package passbyvalue;

public class Test {
    public static void main(String[] args) {
        SwapExample swapExample = new SwapExample();
        int c = 10;
        int d = 20;
        System.out.println("C: " + c + " D: " + d);
        swap(c, d);
        System.out.println("C: " + c + " D: " + d);
    }

    public static void swap(int a, int b) {
        int temp = a;
        a=b;
        b= temp;
    }
}
