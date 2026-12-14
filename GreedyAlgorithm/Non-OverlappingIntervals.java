'''
Given an array of intervals intervals where intervals[i] = [starti, endi], return the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping.

Note that intervals which only touch at a point are non-overlapping. For example, [1, 2] and [2, 3] are non-overlapping.

 

Example 1:

Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1
Explanation: [1,3] can be removed and the rest of the intervals are non-overlapping.

'''
#code-
import java.util.*;
public class Main {
    public static int comp(int[] val1,int[] val2){
        return Integer.compare(val1[1],val2[1]);
    }
    public static int maximumNonOverlappingIntervals(int[][] intervals){
        Arrays.sort(intervals,Main::comp);
        int n=intervals.length;
        int cnt=1;
        int lastendtime=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]>=lastendtime){
                cnt=cnt+1;
                lastendtime=intervals[i][1];
            }
        }
        return n-cnt;
    }
    public static void main(String[] args) {
                int[][] intervals = {{0, 5}, {3, 4}, {1, 2}, {5, 9}, {7, 9}};
        
        for (int i = 0; i < intervals.length; i++) {
            System.out.println("Interval " + (i + 1) + " Start: " + intervals[i][0] + " End: " + intervals[i][1]);
        }
        
        int ans = maximumNonOverlappingIntervals(intervals);
        System.out.println("Maximum Non-Overlapping Intervals: " + ans);
       
    }
}
