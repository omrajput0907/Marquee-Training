package Binary_Search;

/**
 * @author omraj
 **/

public class infinite_array {
    public static int binary(int[] nums,int target){
        int i=0,j=1;
        while(target>nums[j]){
            if(target < nums[j]){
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
            }else{
                i=j+1;
                j+=(j-i+1)*2;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums={2,3,5,9,14,16,18};
        int ans=binary(nums,16);
        System.out.println(ans);
    }
}
