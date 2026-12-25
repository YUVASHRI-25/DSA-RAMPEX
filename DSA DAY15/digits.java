
/*import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            long num = Math.abs((long) arr[i]);

            while (num > 0) {
                totalSum += num % 10;
                num = num / 10;
            }
        }
        for (int i = 0; i < n; i++) {
            arr[i] += totalSum;
        }
        Arrays.sort(arr);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}*/

import java.util.*;

class Main {

    static int digitSum(int num) {
        num = Math.abs(num);
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Bubble Sort based on digit sum
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (digitSum(arr[j]) > digitSum(arr[j + 1])) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}