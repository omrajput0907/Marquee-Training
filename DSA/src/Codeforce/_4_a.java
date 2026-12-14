package Codeforce;

/**
 * @author omraj
 * **/

import java.util.Scanner;
public class _4_a{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int nums2=num/2;
        if(nums2%2==0 && nums2>2){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }

    }
}
