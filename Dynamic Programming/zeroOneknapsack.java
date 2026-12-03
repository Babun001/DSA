public class zeroOneknapsack {

    static int knapsackRec(int W, int[] val, int[] wt) {
        if (W == 0)
            return 0;

        return solve(W, val, wt, val.length);

    }
    //recurtion only
    static int solve(int W, int[] val, int[] wt, int i) {
        if (i == 0 || W == 0)
            return 0;

        if (W >= wt[i - 1]) {
            // take
            int take = val[i - 1] + solve(W - wt[i - 1], val, wt, i - 1);

            // not take
            int notTake = solve(W, val, wt, i - 1);

            return Math.max(take, notTake);
        } else {
            return solve(W, val, wt, i - 1);
        }
    }


    // static int solveDp()
    public static void main(String[] args) {
        int[] weight = { 1, 2, 3 };
        int[] value = { 10, 15, 40 };
        int capacity = 5;
        System.out.println(knapsackRec(capacity,value,weight));
    }
}
