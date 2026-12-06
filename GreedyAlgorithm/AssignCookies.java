import java.util.*;
public class Main {
    public static int assignCookies(int[] Student, int[] Cookie){
        int n=Student.length;
        int m=Cookie.length;
        int l=0,r=0;
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        while(l<n && r<m){
            if(Cookie[r]>=Student[l]){
                l++;
            }
            r++;
        }
        return l;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] Student=new int[n];
        for(int i=0;i<n;i++){
            Student[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int[] Cookie=new int[m];
        for(int j=0;j<m;j++){
            Cookie[j]=sc.nextInt();
        }
        System.out.println("Maximum number student which can be satisfied are:"+assignCookies(Student,Cookie));
    }
}
