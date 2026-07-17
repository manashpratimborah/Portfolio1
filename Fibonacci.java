import java.util.Scanner;

public class Fibonacci {

    public static int fibbo(int n){
        if (n<=1) {
            return n;
        }
        return fibbo(n-1)+fibbo(n-2);
    }

    public static void main(String[] args) {
        System.out.print("Enter n: ");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        for(int i = 0; i<num ; i++){
            System.out.print(fibbo(i)+"\t");
        }

    }
    
}
