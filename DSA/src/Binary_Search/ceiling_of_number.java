package Binary_Search;

import javax.xml.stream.events.StartElement;

/**
 * @author omraj
 **/
public class ceiling_of_number {
    public static int ceiling(int[] nums,int target){
        int i=0,j=nums.length-1;
        while(i<j){
            int mid=i+(j-i)/2;
            if(nums[mid]<target){
                i=mid+1;
            }else if(nums[mid]> target){
                j=mid-1;
            }
            else if(nums[mid] == target){
                return mid;
            }
        }
        return nums[j];
    }
    public static int floor(int[] nums,int target){
        int i=0,j=nums.length-1;
        int max=-1;
        while(i<j){
            int mid=i+(j-i)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                i=mid+1;
            }else{
                j=mid-1;
            }
        }
        return nums[i];
    }

    public static void main(String[] args) {
        int[] nums={2,3,5,9,14,16,18};
        int ans=ceiling(nums,15);
        int ans2=floor(nums,15);
        System.out.println("ceiling:"+ans);
        System.out.println("floor:"+ans2);
    }
}
