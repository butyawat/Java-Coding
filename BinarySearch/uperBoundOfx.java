package BinarySearch;

import java.util.Scanner;

public class uperBoundOfx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     System.out.println("Enter array length: ");
     int n = sc.nextInt();
     System.out.println("Enter array of size n: ");
     int [] arr = new int[n];
     for(int i=0; i<n; i++){
        arr[i] = sc.nextInt();
     }
     
     System.out.println("Enter target: ");
     int target = sc.nextInt();
     int lo;
     int hi;
     lo = 0;
     hi = n-1;
     int ub = n;
     while (lo<=hi) {
        int mid = lo+(hi-lo)/2;
        if(arr[mid]>target){
            ub = Math.min(ub, mid);
            hi = mid-1;
        }
        else lo = mid+1;
     }
     System.out.println("Lower bound is: "+ ub);;

     
    }
}
