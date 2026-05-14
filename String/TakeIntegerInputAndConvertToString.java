package String;

import java.util.Scanner;

public class TakeIntegerInputAndConvertToString {
    public static void main(String[] args) {
        System.out.println("Enter number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = "";
        s+=n;
        System.out.println(s);

    }
    
}
