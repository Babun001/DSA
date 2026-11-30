/**

1. Problem statement
Given an integer array arr of size N and an integer K, find the total number of contiguous subarrays whose sum is exactly equal to K.

Important: A subarray must contain continuous elements. You cannot skip elements.


Examples

Example 1
int[] arr = {1, 2, 3, -2, 2};
int k = 3;
Output: 4


Example 2
int[] arr = {1, 1, 1};
int k = 2;
Output: 2

Example 3
int[] arr = {1, -1, 0};
int k = 0;
Output: 3
 */

import java.util.*;
class subarraysumk{

    //brute-force algo
    static int subarraysumk(int[] a, int k){
        // if(a.length == 1 && k==a[0])return 1;
        int count = 0;
        for(int i=0; i<a.length; i++){
            int sum = 0;
            for(int j=i; j<a.length; j++){
                sum += a[j];
                if(sum == k)count++;
            }
        }
        return count;
    }

    //optimal algo
    static int subarraysumkOptimal(int[] a, int k){
        int n = a.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int ps=0, c=0;


        for(int i=0; i<n; i++){
            ps += a[i];
            int need = ps-k;

            c += map.getOrDefault(need,0);

            map.put(ps, map.getOrDefault(ps,0)+1);
        }
        return c;
    }
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3, -2, 2};
        int k=3,k2=2,k3=0;
        int[] arr2 = {1, 1, 1};
        int[] arr3 = {1, -1, 0};

        System.out.println(subarraysumkOptimal(arr1,k));
        System.out.println(subarraysumkOptimal(arr2,k2));
        System.out.println(subarraysumkOptimal(arr3,k3));
    }
}