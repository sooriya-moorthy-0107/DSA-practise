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
int n0=n;
while(n>0){
int la=n%10;
int l3=la*la*la;
re+=l3;
n=n/10;
}
return (n0==re);
}

public static boolean pert(int n){
    int s=0;
    int n0=n;
    for(int i=1;i<=n/2;i++){
        if(n%i==0){
            s+=i;
        }
    }
    return (n0==s);
}

public static boolean prime(int n){
    for(int i=2;i<=n/2;i++){
        if(n%i==0){
            //System.out.println("false");
            return false;
        }
    }
    //System.out.println("true");
    return true;
}
public static void prn(int n ){
    int c=0;
    for(int i=2;i<=n;i++){
        if(prime(i)){
            c++;
        }
    }
    System.out.println(c);

}
public static int gcd(int a,int b){
    if(b==0) return a;

    return gcd(b,a%b);
}
public static void lcm(int a,int b){
    int lcm=(a*b)/gcd(a,b);

    System.out.println(lcm);
}

public static void div(int n){
    int [] a =new int[n];
    int ii=0;
    for(int i=1;i<=n/2;i++){
        if(n%i==0){
            a[ii++]=i;
        }
    }
    System.out.println(Arrays.toString(Arrays.copyOf(a,ii)));

}
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //pali
       //System.out.println(n==rev(n));
       //big(n);
//	System.out.println(fact(n));
//System.out.println(arm(n));
//System.out.println(pert(n));
//prime(n);
//prn(n);
//int b=sc.nextInt();
//System.out.println(gcd(n,b));
//lcm(n,b);
div(n);
        sc.close();
    }
}
