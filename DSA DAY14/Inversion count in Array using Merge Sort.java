
import java.util.*;

public class Main {

    static int mergesort(int[] arr, int left, int right) {

        int count = 0;

        if (left < right) {

            System.out.println(left + " " + right);

            int mid = (left + right) / 2;

            count += mergesort(arr, left, mid);

            count += mergesort(arr, mid + 1, right);

            count += merge(arr, left, mid, right);
        }

        return count;
    }

    static int merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] l = new int[n1];
        int[] r = new int[n2];

        for (int i = 0; i < n1; i++) {
            l[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            r[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        int count = 0;

        while (i < n1 && j < n2) {

            if (l[i] <= r[j]) {
                arr[k] = l[i];
                i++;
            }
            else {
                arr[k] = r[j];
                j++;

                count += (n1 - i);
            }

            k++;
        }

        while (i < n1) {
            arr[k++] = l[i++];
        }

        while (j < n2) {
            arr[k++] = r[j++];
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = mergesort(arr, 0, n - 1);

        System.out.println(result);

        sc.close();
    }
}
