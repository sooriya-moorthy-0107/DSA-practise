import java.util.*;
public class bm {
    public static int rev(int n){
        int r=0;
        while(n>0){
            int l=n%10;
            r=(r*10)+l;
            n=n/10;

        }
        return r;
    }
    public static void big(int n){
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //pali
       System.out.println(n==rev(n));
        
        sc.close();
    }
}
