package dsa;

public class CountNumber {

    public static void main(String[] args) {
        int num = 12345;

        System.out.println(count(num));;
    }

    private static int count(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;
        }
        return count;
    }
}
