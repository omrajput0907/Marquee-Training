package Binary_Search;

/**
 * @author omraj
 **/
public class first {
    public static void main(String[] args){
        int[] nums={1,2,3,4,5,6,7,8};
        int[] nums2={8,7,6,5,4,3,2,1};
        int target=5;
        int i=0,j=nums.length-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(nums2[mid]<target){
                j=mid-1;
            }
            else if(nums2[mid] > target){
                i=mid+1;
            }else{
                System.out.println(mid);
                break;
            }
        }
//        while(i<=j){
//            int mid=i+(j-i)/2;
//            if(nums[mid]>target){
//                j=mid-1;
//            }
//            else if(nums[mid] < target){
//                i=mid+1;
//            }else{
//                System.out.println(mid);
//                break;
//            }
//        }


    }


}
