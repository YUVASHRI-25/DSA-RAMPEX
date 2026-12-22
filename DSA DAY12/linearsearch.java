
import java.util.*;

public class Main {

    static int linearSearch(int[] arr, int n, int target) {

        for (int i = 0; i < n; i++) {

            System.out.println("Comparing " + target + " with " + arr[i] +
                               " (Iteration " + (i + 1) + ")");

            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int result = linearSearch(arr, n, target);

        if (result != -1) {
            System.out.println("Employee ID found at index " + result);
        } else {
            System.out.println("Employee ID not found");
        }
    }
}
