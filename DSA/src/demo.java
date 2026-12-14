/**
 * @author omraj
 **/

public class demo {
    public static void main(String[] args){
//        long[] arr={1,3,5,7,2};
//        int max=100000;
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]%2==0 && arr[j]%2==0 && j-i<=max) {
//                    max = j - i;
//                }
//            }
//        }
//        if(max==100000){
//            System.out.println(-1);
//        }else{
//            System.out.println(max);
//        }
        long[] arr={1,2,3,1,4,2};
        
        int max=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]==arr[j] && j-i>=max){
                    max=j-i;
                }
            }
        }
        System.out.println(max);
    }
}
