import java.util.*;
public class Main {
   public static int toggleBit(int n,int i){
    return (n ^ (1<<i));
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int i=sc.nextInt();
        System.out.println("Result:"+toggleBit(a,i));
    }
}
