import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueEvenRemove {
    public static void main(String[] args) {
        Queue <Integer>  que = new LinkedList<>();
        Queue <Integer>  newque = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        for (int i = 0; i< n; i++){
            System.out.println("Enter element: ");
            int ele = sc.nextInt();
            que.add(ele);
        }
        System.out.println(que);
        int index = 0;
        while(!que.isEmpty()){
            int element = que.poll();
            if( index%2 != 0){
                newque.add(element);
            }
            index++;
        }
        que = newque;
        System.out.println(que);
        
    }
    
}
