import java.util.*;
public class Main {
   public static boolean checkpower2(int n){
    return n>0 && ((n & (n-1))==0);
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        
        System.out.println("Result:"+checkpower2(a));
    }
}
