
import java.util.*;

public class GCDandLCM {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    static int lcm(int a, int b) {
        return (a / gcd(a, b) * b);
    }

    static int gcdArray(int[] a) {
        if (a == null || a.length == 0)
            return 0;
        int result = a[0];
        for (int i = 1; i < a.length; i++) {
            result = gcd(result, a[i]);
        }
        return result;
    }

    static int lcmArray(int[] a) {
        if (a == null || a.length == 0)
            return 0;
        int result = a[0];
        for (int i = 1; i < a.length; i++) {
            result = lcm(result, a[i]);
        }
        return result;
    }

    static int countSubarray(int[] a, int k) {
        if(a==null||a.length==0)return 0;
        int n = a.length;
        int count = 0;
        for(int i=0;i<n;i++){
            int currentGCD = 0;
            for(int j=i;j<n;j++){
                currentGCD = gcd(currentGCD,a[j]);

                if(currentGCD == k)count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        // int[] arr = {12, 18, 24};
        // int [] arr = {5, 10, 15};
        // int[] arr = { 2, 4, 6 };
        // int[] arr = { 5,10,15};
        // int K = 5;
        int[] arr = {6, 12, 18, 24};
int K = 6;
        System.out.println(gcdArray(arr));
        System.out.println(lcmArray(arr));
        System.out.println(countSubarray(arr, K));
    }
}
