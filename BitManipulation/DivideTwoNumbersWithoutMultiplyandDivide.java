import java.util.*;
public class Main {
    public static int divide(int dividend,int divisor){
        //edge cases
        if(dividend==divisor) return 1;
        if(dividend==Integer.MIN_VALUE && divisor==-1) return Integer.MAX_VALUE;
        if(divisor==1) return dividend;

        boolean sign=true;
        if(dividend>=0 && divisor<0) sign=false;
        else if(dividend<0 && divisor>0) sign=false;
        long n=dividend;
        long d=divisor;
        n=Math.abs(n);
        d=Math.abs(d);
        int ans=0;
        while(n>=d){
            int cnt=0;
            while(n>=(d<<(cnt+1))){
                cnt++;
            }
            ans+=(1<<cnt);
            n-=d<<cnt;

        }
        if(ans==(1<<31) && sign) return Integer.MAX_VALUE;
        if(ans==(1<<31) && !sign) return Integer.MIN_VALUE;
        return sign?ans:(~ans+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int dividend=sc.nextInt();
        int divisor=sc.nextInt();
        System.out.println("answer is:"+divide(dividend,divisor));
    }
}
