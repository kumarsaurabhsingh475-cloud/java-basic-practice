package sorting;

public class CyclicSortQuestionOne {

    public static void main(String[] args) {
        int[] missingNoArr = {0,1,3,2};
        int theMissingNumber = findTheMissingNumber(missingNoArr);
        System.out.println(theMissingNumber);
    }

    private static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static int findTheMissingNumber(int[] arr) {
        // array start from 0-n

        int i = 0;
        while(i < arr.length) {
            int correctIndex = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j) {
                return j;
            }
        }
        return -1;
    }

}
