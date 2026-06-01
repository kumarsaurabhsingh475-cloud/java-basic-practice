public class LinearSearch {

    public static void main(String[] args) {
        int[] arr = {-21, -50, -70, -6, -11, 12};
        int min = getMin(arr);
        System.out.println(min);
        System.out.println();
        int max = getMax(arr);
        System.out.println(max);
    }

    static int getMin(int[] arr) {
        int answer = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < answer) {
                answer = arr[i];
            }
        }
        return answer;
    }

    static int getMax(int[] arr) {
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > ans) {
                ans = arr[i];
            }
        }
        return ans;
    }

}
