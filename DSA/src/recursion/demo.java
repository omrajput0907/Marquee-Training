package recursion;

/**
 * @author omraj
 **/
public class demo {
    public static int bs(int s,int e,int target,int[] nums){
        int st=0,ed=nums.length-1;
        int mid=s+(e-s)/2;

        if(nums[mid]==target){
            return mid;
        }
        if(nums[mid]<target){
            st=mid+1;
            return bs(st,ed,target,nums);
        }else if(nums[mid]>target){
            ed=mid-1;
            return bs(st,ed,target,nums);
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,6,7,8};
        System.out.println(bs(0,nums.length,1,nums));
    }
}
