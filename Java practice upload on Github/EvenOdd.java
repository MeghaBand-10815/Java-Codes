import java.util.Scanner;
public class EvenOdd{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number: ");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd number");
        }

        System.out.println("Enter number: ");
        int a=sc.nextInt();
        if(a%2==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd number");
        }

        System.out.println("Enter number: ");
        int b=sc.nextInt();
        if(b%2==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd number");
        }
         sc.close();
    }
}