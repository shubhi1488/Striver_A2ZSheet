import java.util.*;
public class Main {
    public static List<List<Integer>>powerSet(int[] nums){
        int n=nums.length;
        List<List<Integer>>ans=new ArrayList<>();
        int subset=(1<<n);
        for(int num=0;num<subset;num++){
            List<Integer>ls=new ArrayList<>();
            for(int i=0;i<n;i++){
                if((num&(1<<i))!=0){
                    ls.add(nums[i]);
                }
            }
            ans.add(ls);
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        List<List<Integer>>ans=powerSet(nums);
        System.out.print(ans);
    }
}
