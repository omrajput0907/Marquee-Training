/**
 * @author omraj
 **/
public class Patterns_loop {
    public static void printpat(int i,int j,int n){
        if(i>=j || i+j>=n*2){
            System.out.print("*");
        }
        else{
            System.out.print(".");
        }




//        if(n==j+i-1){
//            System.out.print("*");
//        }else{
//            System.out.print(".");
//        }
    }
    public static void next(int i,int j,int n){
        if(i+j<=n+1 || j-i>=n-1){
            System.out.print("*");
        }else{
            System.out.print(".");
        }
    }
    public static void main(String[] args){
        int n=1 ;
            for(int i=1;i<=n;i++){
                for(int j=1;j<=(n*2)-1;j++){
                    printpat(i,j,n);
                }
                System.out.println();
            }
            for(int i=2;i<=n;i++){
                for(int j=1;j<=(n*2)-1;j++){
                    next(i,j,n);
                }
                System.out.println();
            }

        /*
         **
         **
         ****
         ****
         ******
         ******
//        */
//        for(int i=0;i<=n;i++){
//            for(int j=0;j<i;j+=2){
//                System.out.print("*");
//            }
//            for(int j=0;j<i;j+=2){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        /*

            *
           * *
          *   *
         *     *

        */



//        int n=3;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print('*');
//            }
//            System.out.print(' ');
//        }

//
//
//        for(int i=0;i<5;i++){
//            for(int j=0;j<5;j++){
//               if(i==0 || i==4 || j==0 || j==4){
//                   System.out.print ("* ");
//
//               }else{
//                   System.out.print("  ");
//               }
//            }
//            System.out.println(" ");
//        }



//        triangle  :)
//        for(int i=0;i<=5;i++){
//
//            for(int j=1;j<=i;j++){
//                System.out.print("*");
//            }
//            System.out.println("*");
//        }
    }
}
