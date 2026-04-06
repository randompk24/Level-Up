import java.util.*;

public class sortRotate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        boolean isRoated = false;

        int count = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                count++;
            }
        }

        if (arr[n - 1] > arr[0]) {
            count++;
        }

        if (count <= 1) {
            isRoated = true;
        }

        System.out.println(isRoated);
    }
}
