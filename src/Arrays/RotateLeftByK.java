package Arrays;

import java.util.Scanner;

public class RotateLeftByK {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        k = k % n;

        System.out.print("Original Array: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        int[] temp = new int[n];
        int index = 0;

        for (int i = k; i < n; i++) {
            temp[index++] = arr[i];
        }

        for (int i = 0; i < k; i++) {
            temp[index++] = arr[i];
        }

        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }

        System.out.print("\nRotated Array: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        sc.close();
    }
}