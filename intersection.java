import java.util.*;

public class intersection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int arr[] = new int[n];
        int nums[] = new int[m];
        int result[] = new int[m + n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for (int j = 0; j < nums.length; j++) {
            nums[j] = sc.nextInt();
        }

        Arrays.sort(nums);

        int i = 0;
        int j = 0;
        int index = 0;
        int lastUsed = Integer.MAX_VALUE;

        while (i < arr.length && j < nums.length) {

            if (arr[i] == nums[j]) {
                if (arr[i] != lastUsed) {
                    result[index] = arr[i];
                    index++;
                    lastUsed = arr[i];
                }
                i++;
                j++;
            } else if (arr[i] < nums[j]) {
                i++;
            } else {
                j++;
            }
        }

        for (int k = 0; k < index; k++) {
            System.out.print(result[k] + " ");
        }

    }
}
