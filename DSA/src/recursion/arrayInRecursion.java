package recursion;

/**
 * @author omraj
 **/
public class arrayInRecursion {
    static boolean sortedOrNot(int[] nums,int n){
        if(n==nums.length-1) {
            return true;
        }
        return nums[n]<nums[n+1] && sortedOrNot(nums, n+1);

    }
    static int linearSearch(int[] nums,int target,int n){
        if(n==nums.length){
            return -1;
        }
        if(nums[n]==target){
            return n;
        }
        return linearSearch(nums, target, n+1);
    }
    public static void main(String[] args) {
        int[] nums={1,2,34,5,6,7,8};
        System.out.println(linearSearch(nums,8,0));
//        System.out.println(sortedOrNot(nums,0));
    }
}
