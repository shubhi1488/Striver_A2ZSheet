import java.util.*;
public class Main {
    public static int convertToDecimal(String x){
        int len=x.length();
        int p2=1;
        int num=0;
        for(int i=len-1;i>=0;i--){
            if(x.charAt(i)=='1'){
                num=num+p2;
            }
            p2=p2*2;
        }
        return num;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String x=sc.next();
        System.out.println("Decimal form of given binary:"+convertToDecimal(x));
        
    }
}
