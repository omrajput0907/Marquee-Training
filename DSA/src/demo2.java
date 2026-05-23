/**
 * @author omraj
 **/
public class demo2 {
    public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            int ft=1;
            for(int j=1;j<=(n*2)-1;j++) {
                if (i + j >= (n + 1) && j - i <= n - 1) {
                    if (ft == 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                    ft = 1 - ft;
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            int ft=1;
            for(int j=1;j<=(n*2)-1;j++) {
                if (i + j >= (n + 1) && j - i <= n - 1) {
                    if (ft == 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                    ft = 1 - ft;
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
