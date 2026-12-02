import java.util.*;
public class base{
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
   int[] scores = {45, 82, 91, 60};
   for (int a : scores){
    if (a>=50){
        System.out.println("Good"+"  "+a);
    }
    else{
        System.out.println("bad");
    }
   }
   sc.close();
}
}

