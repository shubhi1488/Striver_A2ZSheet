import java.util.*;
public class Main {
   public static int setrightmostbitset(int n){
    return (n|(n+1));
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        
        System.out.println("Result:"+setrightmostbitset(a));
    }
}
