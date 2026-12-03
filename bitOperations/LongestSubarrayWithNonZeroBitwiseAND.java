    /**
    You are given an integer array arr of size N.

    Your task is to find the maximum length of a contiguous subarray such that the bitwise AND of all elements in that subarray is non-zero.

    A subarray is a contiguous sequence of elements from the original array.

    If no valid subarray exists, return 0.
    Constraints
    - \(1 \leq N \leq 10^5\)
    - \(0 \leq arr[i] \leq 10^9\)
    - The array contains non-negative integers.
    Input Format
    - First line: An integer N.
    - Second line: N space-separated integers.
    Output Format
    Print a single integer representing the maximum length of a valid subarray.
    * 
    * 
    */


    class LongestAnd{

        static int longestSubArrayUsingAND(int[] a){
            if(a.length == 0)return 0;
            if(a.length == 1)return 1;
            int i=0, j=i+1, and=a[i], max=0;
            while(j<a.length){
                and =and & a[j];
                if(and != 0){
                    max = Math.max(max,j-i+1);
                    j++;
                }else{
                    i++;
                    j=i+1;
                    and = a[i];
                }
            }
            return max;
        }
        public static void main(String[] args){
            int[] a = {1, 2, 4, 8};

            System.out.println(longestSubArrayUsingAND(a));
        }
    }