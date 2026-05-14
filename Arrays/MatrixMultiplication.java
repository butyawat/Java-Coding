import java.util.Scanner;

public class MatrixMultiplication   {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sizes of matrix in row and column");
        int m = sc.nextInt();
        int n=sc.nextInt();
        int[][] a = new int[m][n];
        System.out.println("Enter first Array");

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                a[i][j]=sc.nextInt();
            }
        }
        int[][] b = new int[n][m];
        System.out.println("Enter second Array");

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                b[i][j]=sc.nextInt();
            }
        }


        if(a[0].length!=b.length) System.out.println("Multiplication is not possible");
        else{
            int[][] c = new int[a.length][b[0].length];
            for(int i= 0; i<c.length; i++){
                for(int j = 0; j<c[0].length; j++){
                    for(int k1 = 0; k1<b.length; k1++){
                        c[i][j] +=a[i][k1]*b[k1][j];                        
                    }
                    System.out.print(c[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}