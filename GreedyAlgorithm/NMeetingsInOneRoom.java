'''
Given one meeting room and N meetings represented by two arrays, start and end, where start[i] represents the start time of the ith meeting and end[i] represents the end time of the ith meeting, determine the maximum number of meetings that can be accommodated in the meeting room if only one meeting can be held at a time. A meeting starting at the same time another meeting ends is considered overlapping.
Example 1:

Input : Start = [1, 3, 0, 5, 8, 5] , End = [2, 4, 6, 7, 9, 9]

Output : 4

Explanation : The meetings that can be accommodated in meeting room are (1,2) , (3,4) , (5,7) , (8,9).

'''
#code-
import java.util.*;
public class Main {
    static class CustomComp implements Comparator<int[]>{
        public int compare(int[] a,int[] b){
            return Integer.compare(a[1],b[1]);
        }
    }
    public static int meetings(int[] start,int[] end){
        int n=start.length;
        List<int[]>arr=new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(new int[]{start[i],end[i]});
        }
        Collections.sort(arr,new CustomComp());
        int cnt=1;
        int freeTime=arr.get(0)[1];
        for(int i=1;i<n;i++){
            if(arr.get(i)[0]>freeTime){
                cnt=cnt+1;
                freeTime=arr.get(i)[1];
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] start=new int[n];
        for(int i=0;i<n;i++){
            start[i]=sc.nextInt();
        }
        int[] end=new int[n];
        for(int i=0;i<n;i++){
            end[i]=sc.nextInt();
        }
        System.out.println("Maximum meetings that can be accomodated are:"+meetings(start,end));
    }

}
