#brute force- hashmap one of single number I
  #optimal solution- using bitwise xor and & and ~ operators-
  import java.util.*;
public class Main {
    public static int singleNumberII(int[] nums){
    int ones=0;
    int twos=0;
    for(int i=0;i<nums.length;i++){
        ones=(ones^nums[i])&~twos;
        twos=(twos^nums[i])&~ones;
    }
    return ones;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("Element appearing once:"+singleNumberII(nums));
    }
}
