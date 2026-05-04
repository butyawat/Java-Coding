//package Arrays;

public class reverseAnArray {
    public static void main(String[] args) {
        int[] arr = {30,10,40,23,89,34};
      for(int ele:arr){
        System.out.print(ele+" ");
      }

      System.out.println();
      int i = 0;
      int j = arr.length-1;
      while(i<=j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;
      }
      for(int ele:arr){
        System.out.print(ele+" ");
      }
    }
}
