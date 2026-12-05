import java.util.*;
public class Main {
   public static int clearithbit(int n,int i){
    return (n & ~(1<<i));
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int pos=sc.nextInt();
        System.out.println("Result:"+clearithbit(a,pos));
    }
}
