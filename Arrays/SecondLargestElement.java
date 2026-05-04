//package Arrays;

import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        //print array
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();


        int mx = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            mx = Math.max(mx, arr[i]);
        }
        System.out.println("Maximum element of array is: "+ mx);

        //Second largest element
        int secondLargest = Integer.MIN_VALUE;
        /* for(int i=0; i<n; i++){
            if(secondLargest<arr[i] && mx>arr[i]) secondLargest = arr[i];           
        }
        System.out.println("Second largest is: "+ secondLargest);
 */


        // other method to find second largest
        for(int i=0; i<n; i++){
            if(arr[i]!=mx){
                secondLargest=Math.max(secondLargest, arr[i]);
            }
        }
        System.out.println(secondLargest);
    }
    
}
