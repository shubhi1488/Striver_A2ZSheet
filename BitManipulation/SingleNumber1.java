#Brute force- using HashMap
  import java.util.*;
public class Main {
    public static int singleNumber(int[] nums){
      HashMap<Integer,Integer>mpp=new HashMap<>();
      for(int num:nums){
        mpp.put(num,mpp.getOrDefault(num,0)+1);
      }
      for(int key:mpp.keySet()){
        if(mpp.get(key)==1){
            return key;
        }
      }
      return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("Element appearing once:"+singleNumber(nums));
    }
}
#optimal approach- using bit manipulation
  import java.util.*;
public class Main {
    public static int singleNumber(int[] nums){
     int xor=0;
     for(int i=0;i<nums.length;i++){
        xor^=nums[i];
     }
     return xor;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("Element appearing once:"+singleNumber(nums));
    }
}
