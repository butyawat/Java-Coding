package String;

public class returnStringOfMaxValue {
    public static String purify(String s){
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i)!='0') return s.substring(i);
        }
        return s;
    }
    public static String max(String a, String b){
        String s = purify(a), t = purify(b);
        if(s.length()>t.length()) return a;
        if(s.length()<t.length()) return b;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>t.charAt(i)) return a;
            else return b;
        }
        if(a.length()>=t.length()) return a;
        else return b;
    }
    public static void main(String[] args) {
        String[] arr = {"00567","76547","56354","0025"};
        String maxs = arr[0];
        for(int i=1; i<arr.length; i++){
            maxs = max(maxs, arr[i]);
        }
        System.out.println(maxs);

    }
    
}
