import java.util.Scanner;

/**
 * @author omraj
 **/
public class Day4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long num=sc.nextLong();
        if(num>=0){
            if(num%2==0)
                System.out.println("number is Positive and Even");
            else
                System.out.println("Number is Positive and Odd");
        }else
            System.out.println("Number is Negative");



//        type convertion
//        long x=1000000;
//        float y=(float)x;
//        System.out.println(y);



//        char ch=sc.nextLine().charAt(0);
//        int x=(int) ch;//converting character to the Ascii value by explicit type convertion



//        long z=1000000000000000000L;
//        int y=(int)z;
//        System.out.println(y);
//        System.out.println(x);

//        Factorial :)
//        int num=sc.nextInt();
//        int value=1;
//        while(num!=0){
//            value*=num;
//            num--;
//        }
//        System.out.print(value);

//        :)
//        seeing if the value of char is upper or lower by ascii values
//        char ch=sc.next().charAt(0);
//        if(ch>=65 && ch<=90)
//            System.out.println("1");
//        else if(ch>=96 && ch<=122)
//            System.out.println("0");
//        else
//            System.out.println("-1");
    }
}
