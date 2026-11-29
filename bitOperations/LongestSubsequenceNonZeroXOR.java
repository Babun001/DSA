class nonZeroXor{
    static boolean nonZero(int[] a){
        for(int b:a){
            if(b != 0){
                return true;
            }
        }
        return false;
    }
    public static int checkLongestSubsequenceXorNotEqZero(int[] a){
        if(a.length == 1){
            return 1;
        }
        int allXOR=a[0];
        for(int i=1;i<a.length; i++){
            allXOR ^= a[i];
        }

        if(allXOR != 0){
            return a.length;
        }

        boolean allZero = !nonZero(a);

        if(allXOR == 0 && !allZero){
            return a.length-1;
        }
        
        return 0;
    }
    public static void main(String [] args){
        int[] ar = {5, 5, 5, 5};
        // System.out.println(nonZero(ar));
        System.out.println(checkLongestSubsequenceXorNotEqZero(ar));
    }
}