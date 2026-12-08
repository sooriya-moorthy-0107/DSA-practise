import java.util.*;
public class bs {
    public static void revstr(List<Character> l){
        for(int i=l.size()-1;i>=0;i--){
            System.out.print(l.get(i));
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        //System.out.println(n);
        List<Character> s = Arrays.asList('h', 'e', 'l', 'l', 'o');
        revstr(s);
        sc.close();
    }
    
}
