//package Arrays;

import java.util.Scanner;

public class maximumElementinArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //to find maximum elements in array

        int mx = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i]>mx) mx = arr[i];
        }
        System.out.println(mx);
    }    
}
