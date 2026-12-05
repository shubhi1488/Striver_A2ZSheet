import java.util.*;
public class Main {
    public static String convertToBinary(int n){
        String res="";
        while(n>0){
            if(n%2==1) res+='1';
            else res+='0';
            n=n/2;
        }
        String reversed=new StringBuilder(res).reverse().toString();
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Binary form of number:"+convertToBinary(n));
        
    }
}
