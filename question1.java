import java.util.*;

public class question1{
      public  static void   checkage(int age){


        if(age<18){
            System.out.println("you are not aplicable");
        }else{
            System.out.println("you are aplicable");
        }
      
      return ;
    }
public static void main(String[]args){

    Scanner sc = new Scanner(System.in);
    int age = sc.nextInt();
    
   checkage(age);
  }    
    
}
