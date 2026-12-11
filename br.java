import java.util.*;

public class br {

    public static int sumn(int n){
       return n==1 ? 1: n+sumn(n-1);
    }
    public static int recc(int n){
        return n==1 ? 1: n*recc(n-1);
    }

    public static int sumarr(int [] arr){
        return helpsumarr(arr,0);
    }
    public static int helpsumarr(int[] a,int i){
        return i>=a.length ? 0 : a[i]+helpsumarr(a,i+1);
    }
    public static int fib(int n){
        return n<=1 ? n : fib(n-1)+fib(n-2);
    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n);
        //System.out.println(recc(n));
       // int[] a={12,9,17};
//        System.out.println(sumarr(a));
        System.out.println(fib(n));
        sc.close();

    }
}
