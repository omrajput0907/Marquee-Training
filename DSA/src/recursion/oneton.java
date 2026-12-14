package recursion;

/**
 * @author omraj
 **/


public class oneton {
//    static void fun(int s,int n){
//        if(s==n){
//            System.out.print(s);
//            return;
//        }
//        System.out.print(s);
//        fun(s+1,n);
//    }
//    static void fun(int n){
//        if(n==1){
//            System.out.print(1);
//            return;
//        }
//        fun(n-1);
//        System.out.print(n);
//
//    }

//    static int fun(int n){
//        if(n==1){
//            return 1;
//        }
//        return fun(n-1)+n;
//    }
    static int fun(int n){
        if(n==0){
            return 1;
        }
        int curr=n%10;
        return curr*fun(n/10);
    }
    static int gcd(int a,int b){
        if(a==1 || a==0){
            return b;
        }
        return gcd(b%a,a);
    }

    static int c=0;

    static int zero(int n){

        if(n%10 == n){

            return n;
        }
        if(n%10 == 0){
            c++;
        }

        return zero(n/10);
    }

    public static void main(String[] args) {
        System.out.println(zero(120332000));
//        System.out.println(rev(1234));
//        System.out.println(gcd(12,18));
    }
}
