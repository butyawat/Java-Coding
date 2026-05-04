import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class reverseQueueUsingStack {

    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        que.add(4);
        que.add(5);
        que.add(6);
        que.add(7);
        System.out.println(que);
        while(!que.isEmpty()){
            st.push(que.remove());
        }
        while (!st.isEmpty()) {
            System.out.println(st.pop());
        }
    }
    
}
