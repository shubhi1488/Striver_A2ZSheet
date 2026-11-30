#Brute force-using hashmap-
  import java.util.*;
public class Main {
    public static int[] singleNumberIII(int[] nums){
        int[] ls=new int[2];
        HashMap<Integer,Integer>mpp=new HashMap<>();
        for(int num:nums){
            mpp.put(num,mpp.getOrDefault(num,0)+1);
        }
        int idx=0;
        for(int key:mpp.keySet()){
            if(mpp.get(key)==1){
                ls[idx++]=key;
            }
        }
        return ls;
    
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int[] ls=singleNumberIII(nums);
        for(int i=0;i<ls.length;i++){
            System.out.print("["+ls[i]+"]");
        }
#optimal solution-
  class Solution {
    public int[] singleNumber(int[] nums) {
        long xor=0;
        for(int i=0;i<nums.length;i++){
            xor=(xor^nums[i]);
        }       
        int right=(int)(xor&xor-1)^(int)xor;
        int b1=0;
        int b2=0;
        for(int i=0;i<nums.length;i++){
            if((nums[i] & right)!=0){
                b1=b1^nums[i];
            }
            else b2=b2^nums[i];

        }
        if(b1>b2) return new int[]{b1,b2};
        return new int[]{b2,b1};
    }
}
  
