import java.util.Scanner;

/**
 * @author omraj
 **/
public class Scanner_Day3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
//        int num=sc.nextInt();
//        long Lnume=sc.nextLong();
//        boolean bool=sc.nextBoolean();
//        short snume=sc.nextShort();
//        float fnume=sc.nextFloat();
        double dnume=sc.nextDouble();
        sc.nextLine();
        String name=sc.nextLine();
       
        String name2=sc.next();
       sc.close();

//        System.out.println(num);
//        System.out.println(Lnume);
//        System.out.println(bool);
//        System.out.println(snume);
//        System.out.println(fnume);
        System.out.println(dnume);
        System.out.println(name);
        System.out.println(name2);
    }
}
