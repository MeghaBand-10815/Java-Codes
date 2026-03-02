import java.util.Scanner;
public class PosNeg {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number: ");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("Positive");
        }else if(n<0){
            System.out.println("Negative");
        }else{
            System.out.println("Zero");
        }

        int a=sc.nextInt();
        if(a>0){
            System.out.println("Positive");
        }else if(a<0){
            System.out.println("Negative");
        }else{
            System.out.println("Zero");
        }

        int b=sc.nextInt();
        if(b>0){
            System.out.println("Positive");
        }else if(b<0){
            System.out.println("Negative");
        }else{
            System.out.println("Zero");
        }
        sc.close();
    }
    
}
