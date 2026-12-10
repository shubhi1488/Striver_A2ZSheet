'''
A software engineer is tasked with using the shortest job first (SJF) policy to calculate the average waiting time for each process. The shortest job first also known as shortest job next (SJN) scheduling policy selects the waiting process with the least execution time to run next.

You are given an array of integers bt of size n representing the burst times (execution times) of n processes.

Your task is to calculate the average waiting time for all processes when scheduled using the SJF policy. The waiting time of a process is the total time a process has to wait before its execution starts, which is the sum of burst times of all previously executed processes.

Return the floor of the average waiting time, i.e., the largest whole number less than or equal to the actual average.
Example 1:

Input : bt = [4, 1, 3, 7, 2]

Output : 4

Explanation : The total waiting time is 20.

So the average waiting time will be 20/5 => 4.

'''
#code-
import java.util.*;
public class Main {
    public static long sjf(int[] process){
        int n=process.length;
        Arrays.sort(process);
        long wtTime=0;
        long t=0;
        for(int i=0;i<n;i++){
            wtTime+=t;
            t+=process[i];
        }
        return wtTime/n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] process=new int[n];
        for(int i=0;i<n;i++){
            process[i]=sc.nextInt();
        }
        System.out.println("Average minimum time for each process:"+sjf(process));
    }
}
