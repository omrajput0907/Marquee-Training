/**
 * @author omraj
 **/
public class Second_digit {
    public static int secondDigit(int n,int k){
        if(k==0) {
            return n%10;
        }
        return secondDigit(n /10, --k);
    }

    public static void main(String[] args) {
        System.out.println(secondDigit(123,2));
    }
}
