import java.util.Scanner;

public class Sum_Of_First_n_Natural_Numbers{

    public void Sum(){
        Scanner sc=new Scanner(System.in);

        int sum=0,end;
        System.out.println("-------------Program To Print Sum Of n Natural Numbers-------------");
        System.out.println("Enter Number Till Which You Want Sum Of Natural Numbers:");
        end=sc.nextInt();

        for (int i = 0;i<=end; i++) {
            sum=sum+i;            
        }
        System.out.println(sum);
    }
}