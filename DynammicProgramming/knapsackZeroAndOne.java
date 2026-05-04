public class knapsackZeroAndOne {
    private static int profit(int i, int[] val, int[] wt, int c, int [][] dp){
        if(i == wt.length) return 0;
        if(dp[i][c]!=-1) return dp[i][c];
        int skip = profit(i+1, val, wt, c, dp);
        if(wt[i]>c) return dp[i][c] = skip;
        int pick = val[i]+profit(i+1, val, wt, c-wt[i], dp);
        return dp[i][c]=Math.max(pick, skip);

    }

    public static void main(String[] args) {
        int[] val ={5,3,9,16};
        int[] wt = {1,2,8,10};
        int c = 8;
        int n = wt.length;
        int[][] dp = new int [n][c+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(profit(0, val, wt, c, dp));

        
    }
    
}
