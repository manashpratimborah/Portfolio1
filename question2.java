import java.util.*;

public class question2{
    public static int plusmethodInt(int a,int b ){
    return a + b;
    }
    public static double plusmethoddouble(double a ,double b){
       return a + b;
    }

    public static void main (String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a: ");
        int a = sc.nextInt();
        System.out.println("enter b: ");
        int b = sc.nextInt();
        int mynum1 = plusmethodInt(a,b);
        System.out.println(mynum1);


      


        System.out.println("enter  double a: ");
         double A = sc.nextDouble();


        System.out.println("enter double  b: ");
        double B = sc.nextDouble();

        double mynum2 = plusmethoddouble( A, B);
        
        System.out.println(mynum2);
    
    }
}