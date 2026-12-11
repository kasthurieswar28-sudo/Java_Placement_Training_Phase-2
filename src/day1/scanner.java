package day1;


import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int arr_size = sc.nextInt();

        int arr[] = new int[arr_size];

      
        for (int i = 0; i < arr_size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

       
        System.out.println("Array elements:");

        for (int i = 0; i < arr_size; i++) {
            System.out.println(arr[i]);
        }
    }
}
