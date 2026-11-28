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
  
