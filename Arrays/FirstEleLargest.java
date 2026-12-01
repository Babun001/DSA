/**

Problem statement
Given an integer array arr of size N, count the number of contiguous subarrays in which the first element is greater than or equal to every other element in that subarray.

In other words:

arr[i] >= arr[j]  Aj E [i, r]

Example 1
Input: int[] arr = {3, 2, 1};
Output: 6

Example 2
Input: int[] arr = {1, 2, 3};
Output: 3

 */

class FirstEle{
    //brute force approach
    static int firstEleLargest(int [] a){
        if(a.length == 0)return -1;
        if(a.length == 1)return 1;

        int n = a.length;
        int count = 0;

        for(int i=0;i<n;i++){
            for(int j=i; j<n;j++){
                if(a[j]<=a[i]){
                    count++;
                }else{
                    break;
                }
            }
        }
        return count;
    }
    public static void main(String[] args){
        int[] arr = {4, 2, 5};
        int[] arr2 = {5, 3, 4, 2, 1};
        int[] arr3 = {4, 1};
        int[] arr4 = {5, 3, 4, 2, 1};
        System.out.println(firstEleLargest(arr4));
    }
}