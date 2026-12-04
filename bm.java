import java.util.*; public class bm {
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
        int c=0;
while (n>0){
int m=n%10;
if (m>c){
c=m;
}
n=n/10;
}

System.out.println ("maximum number is : "+c);
    }

public static int fact(int n ){
if (n==1){
return 1;
}
return n*fact(n-1);
}

public static boolean arm(int n){
int re=0;
while(n>0){
int la=n%10;
int l3=la*la*la;
re=(re*10)+l3;
n=n/10;
}
return (re==n)?true:false;
}

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //pali
       //System.out.println(n==rev(n));
       //big(n);
//	System.out.println(fact(n));
System.out.println(arm(n));
        sc.close();
    }
}
