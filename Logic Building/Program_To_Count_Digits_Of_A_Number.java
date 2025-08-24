public class Program_To_Count_Digits_Of_A_Number{
    public void Count(int number){
        int i = 0,num=number;
        while (num!=0) {
            num=num/10;
            i++;
        }
        System.out.println("Your number has digits = "+i);
    }
}