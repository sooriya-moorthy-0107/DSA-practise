import java.util.*;
public class bs {
    public static void revstr(List<Character> l){
        for(int i=l.size()-1;i>=0;i--){
            System.out.print(l.get(i));
        }

    }
    public static boolean pali(String s){
        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false ;
            }
            l++;
            r--;
        }
        return true;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        //System.out.println(n);
        //List<Character> s = Arrays.asList('h', 'e', 'l', 'l', 'o');
       // revstr(s);
       String s = sc.nextLine();
       System.out.println(pali(s));
        sc.close();
    }
    
}
