public class PowerOfNumber {
    public void exponential(int num,int pow){

        int multiplier=1;
        for (int i = 1; i <=pow; i++) {
            multiplier=multiplier*num;
        }
        System.out.println(multiplier);
    }
}
