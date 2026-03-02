import java.util.Scanner;
public class ProfitLoss {
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter cost price: ");
        int cp=sc.nextInt();
        System.out.println("Enter selling price: ");
        int sp=sc.nextInt();

        if(sp>cp){
            System.out.println("Profit");
        }else if(sp<cp){
            System.out.println("Loss");
        }else{
            System.out.println("No Profit No Loss");
        }
        sc.close();
     }    
}

class ProfitAndLoss {
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter cost price: ");
        int cp=sc.nextInt();
        System.out.println("Enter selling price: ");
        int sp=sc.nextInt();

        if(sp>cp){
            System.out.println("Profit");
        }else if(sp<cp){
            System.out.println("Loss");
        }else{
            System.out.println("No Profit No Loss");
        }
        sc.close();
     }    
}

class ProfitOrLoss {
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter cost price: ");
        int cp=sc.nextInt();
        System.out.println("Enter selling price: ");
        int sp=sc.nextInt();

        if(sp>cp){
            System.out.println("Profit");
        }else if(sp<cp){
            System.out.println("Loss");
        }else{
            System.out.println("No Profit No Loss");
        }
        sc.close();
     }    
}
