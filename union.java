import java.util.*;

public class union {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int arr[] = new int[n];
        int nums[] = new int[m];
        int result[] = new int[n + m];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int j = 0; j < nums.length; j++) {
            nums[j] = sc.nextInt();
        }

        Arrays.sort(arr);
        Arrays.sort(nums);

        int index = 0;
        int i = 0;
        int j = 0;

        while (i < arr.length && j < nums.length) {

            if (arr[i] == nums[j]) {
                result[index] = arr[i];
                index++;
                i++;
                j++;
            } else if (arr[i] < nums[j]) {
                result[index] = arr[i];
                index++;
                i++;
            } else {
                result[index] = nums[j];
                index++;
                j++;
            }
        }

        while (i < arr.length) {
            result[index] = arr[i];
            index++;
            i++;
        }

        while (j < nums.length) {
            result[index] = nums[j];
            index++;
            j++;
        }

        for (int k = 0; k < index; k++) {
            System.out.print(result[k] + " ");
        }
    }
}
