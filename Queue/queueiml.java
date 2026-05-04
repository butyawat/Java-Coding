//package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class queueiml {
    public static void main(String[] args) {
        Queue<Integer> que = new ArrayDeque<>();
        que.add(10);
        que.add(12);
        que.add(1);
        que.add(2);
        System.out.println(que);
        que.poll();
        System.out.println(que);
        System.out.println(que.peek());
        System.out.println(que.size());
        System.out.println(que.isEmpty());
        
        
        
    } 
}
