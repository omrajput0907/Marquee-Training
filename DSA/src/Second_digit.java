/**
 * @author omraj
 **/
public class Second_digit {
    public static int secondDigit(int n){
        if(n<10){
            return 0;
        }
        n/=10;
        int second=n%10;
        return second;
    }

    public static void main(String[] args) {
        System.out.println(secondDigit(123));
    }
}
