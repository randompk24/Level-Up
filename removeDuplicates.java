import java.util.*;

public class removeDuplicates {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        int nums[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
                j--;
            }

            if (!isDuplicate) {
                nums[index] = arr[i];
                index++;
            }
        }

        for (int i = 0; i < index; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
