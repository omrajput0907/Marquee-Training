/**
 * @author omraj
 **/

public class demo {
    public static void main(String[] args){
        int n=-6;
        int nums=Math.abs(n);
        int nums2=nums;
        int rev=0;
        while(nums!=0){
            int temp=nums%10;
            rev=rev*10+temp;
            nums/=10;
        }
        System.out.println(rev);
        if(rev==nums2){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
