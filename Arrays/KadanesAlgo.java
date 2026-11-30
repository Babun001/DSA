class kadanes{
    static int kadaneAlgo(int[] a){
        if(a.length == 0)return -1;
        int sum = a[0];
        int max = a[0];
        for(int i=1; i<a.length;i++){
            sum = Math.max(sum+a[i],a[i]);
            max = Math.max(sum,max);
        }
        return max;
    }
    public static void main(String[] arsg){
        // int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int[] b = {-4, 3, -2, 5, -1, 2, -6, 4};
        System.out.println(kadaneAlgo(b));
    }
}