/*Merge Sort
Merge Sort is a Divide and Conquer sorting algorithm.

It works in two main steps:
1. Divide: Split the array into smaller halves until each part contains only one element.
2. Merge: Combine those small parts in sorted order.*/

import java.util.*;

class Main {

    static void mergesort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int mid = (low + high) / 2;

        mergesort(arr, low, mid);
        mergesort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    static void merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int left = low;
        int right = mid + 1;
        int i = 0;

        while (left <= mid && right <= high) {

            if (arr[left] <= arr[right]) {
                temp[i++] = arr[left++];
            } 
            else {
                temp[i++] = arr[right++];
            }
        }

        while (left <= mid) {
            temp[i++] = arr[left++];
        }

        while (right <= high) {
            temp[i++] = arr[right++];
        }

        for (int j = 0; j < temp.length; j++) {
            arr[low + j] = temp[j];
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        mergesort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

