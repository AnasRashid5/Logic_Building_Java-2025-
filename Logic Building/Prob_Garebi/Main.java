import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n,d,p=0;
    // Oder n(n>1) naans and p(p not = n) plates of nihari
    // You can finish one plate ninari with one naan.
    // If any naans or plates are left game begin.
    // If out of plates but have unfinished naans, will be served half the number of plates from previous round
    // If out of naans but have unfinished plates, will be Served half the  number of naans (rounded down)
    // d belongs to 1 or -1 if if d = 1, then p > n; otherwise p < n.
    // The value of p, such that you win 2 rounds. For given n and d. Output -1 if no such p exists.

    System.out.println("Enter Number Of Naans(n>1)\nEnter D (1 or -1)");
    n=sc.nextInt();
    d=sc.nextInt();
    
    while (d!=1 && d!=-1) {
        System.out.println("Enter Correct Value of D (1 or -1)");
        d=sc.nextInt();
    }
    
   if (d == 1) {
    p = n + 1;   
    while (n/2>=p-n) { 

        if (p - n == n/2) {

            System.out.println("Win " + p);
            return;     //return used here bc if we use break it will only break loop after loop -1 will also be executed but return break the whole program 
        }
        
        p++;  
    }
    System.out.println(-1);
}
else{
    p =1;   
    while (n/2>=p-n) { 

        if (n - p == p/2) {

            System.out.println("Win at p= " + p);
            return;   
        }
        
        p++;  
    }
    System.out.println(-1);

}

    // 1st round ke baad jab jab p ki value half of n(rounded down) se ziada ayegi to lose.

}
}
