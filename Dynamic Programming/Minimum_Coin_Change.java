/*
Problem: Minimum Coin Change (Dynamic Programming)
 Popular DSA Interview Question

Problem Statement
You are given an array of integers coins[], where each element represents a coin denomination, 
and an integer amount representing the target amount.

Your task is to find the minimum number of coins required to make the given amount.

You can use each coin denomination an unlimited number of times.

If it is impossible to make the target amount using the given denominations, return -1.
Example 1
Input:
int[] coins = {1, 2, 5};
int amount = 11;


Output:
3


Explanation:

11 = 5 + 5 + 1

Minimum coins required = 3.
Example 2
Input:
int[] coins = {2};
int amount = 3;


Output:
-1


*/

public class Minimum_Coin_Change {
    static int coinChange(int[] coin, int amount){
        if(amount == 0)return 0;

        int[] amountArray = new int[amount+1];

        for(int i=1;i<=amount; i++){
            amountArray[i] = Integer.MAX_VALUE;

            for(int c:coin){
                if(c<=i && amountArray[i-c] != Integer.MAX_VALUE){
                    amountArray[i] = Math.min(amountArray[i], 1+amountArray[i-c]);
                }
            }
        }

        if(amountArray[amount] == Integer.MAX_VALUE){
            return -1;
        }
        return amountArray[amount];
    }
    public static void main(String [] args){
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println(coinChange(coins,amount));
    }
}
