/*
Problem Statement
You are given two strings text1 and text2.

Your task is to find the length of the longest common subsequence between these two strings.

A subsequence is a sequence of characters that appears in the same relative order in the original string, 
but the characters do not need to be consecutive.

If there is no common subsequence, return 0.
Example 1
Input:
String text1 = "abcde";
String text2 = "ace";

Output:
3

Explanation:

The longest common subsequence is "ace".
- a appears in both strings.
- c appears in both strings.
- e appears in both strings.
Therefore, the answer is 3.
Example 2
Input:
String text1 = "abc";
String text2 = "abc";

Output:
3

*/
import java.util.*;
public class LongestCommonSubsequenc {
    public static int longestCommonSubsequence(String s1, String s2){
        if(s1.length() == 0 || s2.length()==0)return 0;

        int n1 = s1.length();
        int n2 = s2.length();

        int[][] dp = new int[n1+1][n2+1];
        for(int row[]:dp)Arrays.fill(row,-1);

        return solve(s1,s2,n1,n2,dp);
    }
    static int solve(String s1, String s2, int n1, int n2, int[][] dp){
        if(n1 == 0 || n2==0)return 0;

        if(dp[n1][n2] != -1){
            return dp[n1][n2];
        }

        if(s1.charAt(n1-1)==s2.charAt(n2-1)){
            return dp[n1][n2] = 1+solve(s1,s2,n1-1,n2-1,dp);
        }
        return dp[n1][n2]=Math.max(solve(s1,s2,n1-1,n2,dp),solve(s1,s2,n1,n2-1,dp));
    }
    public static void main(String [] arg){
        String text1 = "abc";
        String text2 = "abc";
        // String text1 = "abcbdab";
        // String text2 = "bdcaba";
        System.out.println(longestCommonSubsequence(text1,text2));
    }
}
