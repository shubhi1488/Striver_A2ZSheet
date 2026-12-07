'''
At a lemonade stand, each lemonade costs $5. Customers are standing in a queue to buy from you and order one at a time (in the order specified by bills). Each customer will only buy one lemonade and pay with either a $5, $10, or $20 bill. You must provide the correct change to each customer so that the net transaction is that the customer pays $5.

Note that you do not have any change in hand at first.

Given an integer array bills where bills[i] is the bill the ith customer pays, return true if you can provide every customer with the correct change, or false otherwise.

 

Example 1:

Input: bills = [5,5,5,10,20]
Output: true
Explanation: 
From the first 3 customers, we collect three $5 bills in order.
From the fourth customer, we collect a $10 bill and give back a $5.
From the fifth customer, we give a $10 bill and a $5 bill.
Since all customers got correct change, we output true.

'''

#code-
  import java.util.*;
public class Main {
    public static boolean lemonade(int[] bills){
        int five=0,ten=0;
        for(int bill:bills){
            if(bill==5){
                five=five+1;
            }
            else if(bill==10){
                if(five>0){
                    five=five-1;
                    ten=ten+1;
                }
                else return false;
            }
            else{
                if(ten>0 && five>0){
                    five=five-1;
                    ten=ten-1;
                }
                else if(five>=3){
                    five=five-3;
                }
                else return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] bills=new int[n];
        for(int i=0;i<n;i++){
            bills[i]=sc.nextInt();
        }
        System.out.println("All people were given lemonade:"+lemonade(bills));
    }
}
