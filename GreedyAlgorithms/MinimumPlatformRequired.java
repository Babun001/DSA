import java.util.*;

class minimumPlatform{
    public static int findPlatform(int[] arr, int[] dep) {
        int n = arr.length;

        if(arr.length == 0){
            return 0;
        }
        Arrays.sort(arr);
        Arrays.sort(dep);

        int count = 0;
        int maxOver = 0;

        int i=0,j=0;
        while(i<n){
            if(arr[i]<=dep[j]){
                count++;
                maxOver = Math.max(maxOver, count);
                i++;
            }else if(arr[i]>dep[j]){
                count --;
                j++;
            }
        }
        return maxOver;
    }
    public static void main(String [] args){
        int arr[] = {900, 910, 920, 930};
        int dep[] = {1000, 1010, 1020, 1030};
        System.out.println(findPlatform(arr,dep));
    }
}