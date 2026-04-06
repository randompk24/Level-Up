import java.util.*;

public class moveZeros {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int ind = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[ind] = arr[i];
                ind++;
            }
        }

        while (ind < arr.length) {
            arr[ind] = 0;
            ind++;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
