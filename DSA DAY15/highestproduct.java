

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        Arrays.sort(arr);

        long p1 = arr[n - 1] * arr[n - 2] * arr[n - 3];

        long p2 = arr[0] * arr[1] * arr[n - 1];

        System.out.println(Math.max(p1, p2));
    }
}
