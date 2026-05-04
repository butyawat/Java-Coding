public class unboundedKnapsack {
    private static int profit(int i, int C, int[] val, int[] wt, int[][] dp){
        if(i==wt.length) return 0;
        if(dp[i][C]!=-1) return dp[i][C];
        int skip = profit(i+1,C, val, wt, dp);
        if(wt[i]>C) return dp[i][C] = skip;
        int pick = val[i] + profit(i,C-wt[i], val, wt, dp);
        return dp[i][C] = Math.max(skip, pick);
    }
    public static void main(String[] args) {
        int[] val ={6,3,9,25};
        int[] wt = {2,2,8,9};
        int c = 9;
        int n = wt.length;
        int[][] dp = new int [n][c+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(profit(0, c, val, wt, dp));
       
    }
    
}
