import java.util.*;
public class Main {
   public static boolean checkithbitset(int n,int pos){
    if((n&(1<<pos))!='0') return true;
    return false;
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int pos=sc.nextInt();
        System.out.println("Result:"+checkithbitset(a,pos));
    }
}
