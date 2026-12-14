import java.util.Arrays;

/**
 * @author omraj
 **/
public class matrix {



    public static void main(String[] args) {

        int[] nums={14,43,21,54,18,6};

        int n=nums.length;
        for(int i=0;i<n;i++){
            int max_index=i;
            for(int j=i+1;j<n;j++){
                if(nums[i]<=nums[max_index]){
                    max_index=j;
                }

            }
            int temp=nums[i];
            nums[i]=nums[max_index];
            nums[max_index]=nums[i];
        }
        for(int i:nums){
            System.out.println(i);
        }
//        int [][] nums={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
//        for(int i=0;i<nums.length;i++) {
//            for (int j = 0; j < nums[i].length; j++) {
//                if (i == 0 && j < nums[i].length) {
//                    System.out.print(nums[i][j]);
//                }else if(j==nums[i].length-1){
//                    System.out.print(nums[i][j]);
//                }
//            }
//            for(int j= nums[i].length-1;j>=0;j--) {
//                if (i == nums.length - 1 && j != nums[i].length - 1) {
//                    System.out.print(nums[i][j]);
//                }
//            }
//
//            System.out.print(" ");
//        }
//        char t='2';
//        int temp=0;
//        System.out.println(5%1);
//        String ss="asdn";
//        System.out.println(ss.indexOf(a,l));


    }
}
