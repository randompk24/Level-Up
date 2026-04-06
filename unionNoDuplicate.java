import java.util.*;

public class unionNoDuplicate {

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

        Arrays.sort(arr);

        for (int j = 0; j < nums.length; j++) {
            nums[j] = sc.nextInt();
        }

        Arrays.sort(arr);

        int index = 0;
        int i = 0;
        int j = 0;
        int lastUsed = Integer.MAX_VALUE;

        while (i < arr.length && j < nums.length) {

            if (arr[i] < nums[j]) {
                if (arr[i] != lastUsed) {
                    result[index] = arr[i];
                    index++;
                    lastUsed = arr[i];
                }
                i++;
            } else if (arr[i] > nums[j]) {
                if (nums[j] != lastUsed) {
                    result[index] = nums[j];
                    index++;
                    lastUsed = nums[i];
                }
                j++;
            } else {
                if (nums[i] != lastUsed) {
                    result[index] = arr[i];
                    index++;
                    lastUsed = arr[i];
                }
                i++;
                j++;
            }
        }

        while (i < arr.length) {
            if (arr[i] != lastUsed) {
                result[index] = arr[i];
                index++;
            }
            i++;
        }

        while (j < nums.length) {
            if (nums[j] != lastUsed) {
                result[index] = nums[j];
                index++;
            }
            j++;
        }

        for (int k = 0; k < index; k++) {
            System.out.print(result[k] + " ");
        }
    }
}
