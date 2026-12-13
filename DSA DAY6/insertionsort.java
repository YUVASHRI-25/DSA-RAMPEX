/*Insertion Sort
Main idea: Take one element and insert it into its correct position in the sorted part.*/

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 1; i < n; i++) {

            int key = arr[i];

            int j = i - 1;

            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];

                j--;
            }

            arr[j + 1] = key;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
/*int key = arr[i]	Store current element
int j = i - 1	Check previous element
arr[j] > key	Check if previous element is bigger
arr[j + 1] = arr[j]	Shift bigger element right
arr[j + 1] = key	Insert key in correct position*/
