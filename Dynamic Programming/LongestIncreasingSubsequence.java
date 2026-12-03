/*
Problem Statement
You are given an integer array nums[].

Your task is to find the length of the longest strictly increasing subsequence.

A subsequence is a sequence that can be derived from the original array by deleting zero or more elements without changing the relative order of the remaining elements.

The selected elements do not need to be consecutive.

Important: The subsequence must be strictly increasing. This means the next element must be greater than the previous element.
Example 1
Input:
int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};

Output:
4

Explanation:

One possible longest increasing subsequence is:

{2, 3, 7, 18}

Length = 4.
Example 2
Input:
int[] nums = {0, 1, 0, 3, 2, 3};

Output:
4

Explanation:

One longest increasing subsequence is:

{0, 1, 2, 3}
Example 3
Input:
int[] nums = {7, 7, 7, 7, 7};

Output:
1
*/

public class LongestIncreasingSubsequence {
    public static int lis(int[]a){
        if(a ==  null || a.length==0)return 0;
        int n = a.length;

        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }
        int maxLength = 0;
        int count = 0;
        for(int i=1;i<n; i++){
            for(int j=0; j<=n; j++){
                if(a[i]<a[j]){
                    dp[i] = Math.max(dp[i], 1+a[j]);
                }
            }
        }
        return count+1;
    }
    public static void main(String [] args){
        int[] nums = {7, 7, 7, 7, 7};
        System.out.println(lis(nums));
    }
}
