class xor{
    static int singleNumber(int[] a){
        int xor = 0;
        for(int e:a)xor^=e;
        return xor;
    }
    public static void main(String [] args){
        int[] arr = {4, 1, 2, 1, 2};
        System.out.println(singleNumber(arr));
    }
}