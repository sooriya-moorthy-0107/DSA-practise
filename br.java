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

    public static ArrayList<Character> revstr(ArrayList<Character> s){
        if (s==null || s.size()==0 ){return s;}
        helprevstr(s,0,s.size()-1);
        return s;
    }
    public static void helprevstr(ArrayList<Character> s,int i,int j){
        if (i>=j){return;}
        char temp=s.get(i);
        s.set(i,s.get(j));
        s.set(j,temp);
        helprevstr(s,i+1,j-1);
    }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n);
        //System.out.println(recc(n));
       // int[] a={12,9,17};
//        System.out.println(sumarr(a));
        //System.out.println(fib(n));
        System.out.println(revstr( new ArrayList<>(Arrays.asList('h', 'e', 'l', 'l', 'o'))));
        sc.close();

    }
}
