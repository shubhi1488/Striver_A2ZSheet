import java.util.*;
public class Main {
   public static int setithbitset(int n,int pos){
    return (n|(1<<pos));
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int pos=sc.nextInt();
        System.out.println("Result:"+setithbitset(a,pos));
    }
}
