import java.util.HashSet;

public class Has{
    public static void main(String[] args) {
        HashSet <Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        System.out.println(set);
        System.out.println(set.size());
        System.out.println(set.remove(0));
        for(int ele: set){
            System.out.print(ele+" ");
        }
        Object[] arr = set.toArray();
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }


   }
    
}