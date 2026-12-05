import java.util.*;

public class ba {
    public static int[] toarray(int n, Scanner sc) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        return a;
    }

    public static void sum(int[] a) {
        int s = 0;
        for (int i = 0; i < a.length; i++) {
            s += a[i];
        }
        System.out.println(s);
    }
    public static void count(int[] a) {
        int c = 0;
        for (int i = 0; i < a.length; i++) {
            if(a[i] % 2 == 1) //change 1 to 0 for even 
            {
                c++;
            }
        }
        System.out.println( c );
    }

    public static void cs(int [] a){
        for(int i=0; i<a.length-1; i++){
            if(a[i]>a[i+1]){
                System.out.println("not sorted");
                return;
            }
        }
        System.out.println("sorted");
    }

    public static void rev(int [] a, int n ){
        int [] r =new int[n];
        for (int i =0;i<n;i++){
            r[i]=a[n-i-1];
        }
        System.out.println(Arrays.toString(r));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = toarray(n, sc);
        //sum(a);
        //count(a);
        //cs(a);
        rev(a, n);
        sc.close();
    }
}