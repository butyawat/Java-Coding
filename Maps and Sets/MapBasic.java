import java.util.HashMap;

public class MapBasic {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Raghav", 76);
        map.put("Himanshu", 83);
        map.put("Ayushi", 82);
        map.put("Madhav", 100);
        
        System.out.println(map);
        System.out.println(map.size());
        System.out.println(map.containsKey("Madhav"));
        System.out.println(map.containsValue(76));
        map.remove("Madhav");
        System.out.println(map);
        System.out.println(map.get("Himanshu"));
        
        // Iteration in HashMap by for each loop
        for(String key : map.keySet()){
            int val = map.get(key);
            System.out.println(key+" "+  val);
        }
        System.out.println();
        for(int val : map.values()){
            System.out.println(val);
        }
        for(Object pair : map.entrySet()){
            System.out.println(pair);
        }


       
    }
    
}
