
import java.util.Scanner;

public class Multiplication_Table {

    Scanner sc = new Scanner(System.in);

    int n;

    public void table(int start,int end) {
        System.out.println("Enter Number for table ");
        n=sc.nextInt();
        System.out.println();
        
        for (int i = start; i <=end; i++) {
            int m=n*i;
            System.out.println(n+" X "+i+"="+m);
        }

    }
}
