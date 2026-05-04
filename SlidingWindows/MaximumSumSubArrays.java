public class MaximumSumSubArrays {
    public static void main(String[] args){
        int[] arr = {10,20,1,3,-40,80,10};
        int n = arr.length;
        int k = 2;
        //int maxSum = 0;
        /* for(int i = 0; i<n-k+1; i++){
            int sum = 0;
            for(int j = i; j<k+i; j++){
                sum+=arr[j];
            }
            maxSum = Math.max(maxSum, sum);           
        }
        System.out.println(maxSum); */

        //Optimized solution
        int i=0, j = k-1, sum = 0;
        for(int a= 0; a<k; a++){
            sum+=arr[a];
        }        
        int maxSum = sum;
        i++; j++;
        while(j<n){
            sum = sum-arr[i-1]+ arr[j];
            maxSum = Math.max(maxSum, sum);
        }
        System.out.println(maxSum);       
    }
    
}
