import java.util.*;
public class Main {
    private static int XortillN(int n){
        if(n%4==1) return 1;
        else if(n%4==2) return n+1;
        else if(n%4==3) return 0;
        else return n;
    }
    public static int findXor(int l,int r){
        return XortillN(l-1)^XortillN(r);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int r=sc.nextInt();
        System.out.println("Xor of numbers from l to r :"+findXor(l,r));

        
    }
}
