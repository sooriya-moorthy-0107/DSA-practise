import java.util.*;

public class br {

    public static int sumn(int n){
       return n==1 ? 1: n+sumn(n-1);
    }
    public static int recc(int n){
        return n==1 ? 1: n*recc(n-1);
    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n);
        System.out.println(recc(n));

    }
}
