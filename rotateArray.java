import java.util.*;

public class rotateArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        int a = 0;
        int b = k - 1;
        while (a < b) {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;

            a++;
            b--;
        }

        int l = arr.length - 1;
        while (k < l) {
            int temp = arr[k];
            arr[k] = arr[l];
            arr[l] = temp;

            k++;
            l--;
        }

        for (int m = 0; m < arr.length; m++) {
            System.out.print(arr[m] + " ");
        }

    }
}
