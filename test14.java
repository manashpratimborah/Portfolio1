import java.util.*;

public class test14{
        public static int calculateproduct(int a,int b){
           // int sum = a+b;
            //return sum;
            return a*b;
        }
       
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int product = calculateproduct(a,b);
        System.out.println("product of two numbers is:" +product);
    }
}
