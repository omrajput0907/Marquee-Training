import java.util.Scanner;

/**
 * @author omraj
 **/

public class Random_game_day3 {
    public static void main(String[] args){
        int x=(int)(Math.random() *101);
        Scanner sc=new Scanner(System.in);
        boolean current=false;
        while(current!=true){
            int guess=sc.nextInt();
            if(guess>x){
                System.out.println("Think less");
            }else if(guess<x){
                System.out.println("Think greater");
            }else{
                current=true;
            }
        }
    }
}
