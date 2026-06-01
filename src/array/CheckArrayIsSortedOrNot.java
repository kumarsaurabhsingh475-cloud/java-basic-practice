package array;

public class CheckArrayIsSortedOrNot {

    public static void main(String[] args) {
//        int[] arr = {100, 200, 250, 1000, 4000};
        int[] arr = {1010, 100, 100, 100, 100};

        boolean isAsc = true;
        boolean isDesc = true;
        boolean isEqual = true;


        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i+1]) {
                isAsc = false;
            }
            if (arr[i] < arr[i+1]) {
                isDesc = false;
            }
            if (arr[i] != arr[i+1]) {
                isEqual = false;
            }
        }

        if (isEqual) {
            System.out.println("All the elements are equal");
        } else if (isDesc) {
            System.out.println("Array is sorted in desc");
        } else if (isAsc) {
            System.out.println("Array is sorted in asc");
        } else {
            System.out.println("Array is not sorted.");
        }

        

    }

}
