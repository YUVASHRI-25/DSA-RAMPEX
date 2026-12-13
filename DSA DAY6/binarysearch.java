/*Definition: Binary Search repeatedly divides the search area into two halves to find the target.
Important: Array must be sorted
Understand these three conditions
Condition	Meaning
arr[mid] == target	Element found
arr[mid] < target	Search right half
arr[mid] > target	Search left half*/
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int start = 0;
        int end = n - 1;

        int index = -1;

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                index = mid;
                break;
            }

            else if (arr[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        System.out.println(index);
    }
}
