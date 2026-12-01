/*
You are given an array of jobs. Each job contains three properties:
- Job ID: Unique identifier of the job.
- Deadline: The time by which the job must be completed.
- Profit: The profit earned if the job is completed before or on its deadline.
Each job takes exactly one unit of time to complete.

Your task is to:
1. Find the maximum number of jobs that can be completed.
2. Maximize the total profit by selecting and scheduling jobs.
Return the number of jobs completed and the maximum profit.

Example
int[][] jobs = {
    {1, 4, 20},
    {2, 1, 10},
    {3, 1, 40},
    {4, 1, 30}
};

Each row represents:
{Job ID, Deadline, Profit}


Expected output:
Jobs completed = 2
Maximum profit = 60
*/

import java.util.*;

public class DeadLineAndProfit {

    static int[] getProfit(int[][] a) {
        int[] result = new int[2];

        Arrays.sort(a, (c, b) -> Integer.compare(b[2], c[2]));

        int maxDL = 0;
        for (int i = 0; i < a.length; i++) {
            maxDL = Math.max(maxDL, a[i][1]);
        }

        int[] deadLineArr = new int[maxDL + 1];
        Arrays.fill(deadLineArr, -1);

        int maxProfit = 0;
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (deadLineArr[a[i][1]] == -1) {
                deadLineArr[a[i][1]] = a[i][1];
                maxProfit += a[i][2];
                count++;
            } else {
                for (int j = a[i][1] - 1; j >= 0; j--) {
                    if (deadLineArr[j] == -1) {
                        deadLineArr[j] = a[i][1];
                    } else {
                        j--;
                    }
                }
            }
        }
        return new int[] { maxProfit, count };
    }

    public static void main(String[] args) {
        int[][] jobs = {
                { 1, 5, 10 },
                { 2, 4, 40 },
                { 3, 3, 30 },
                { 4, 2, 20 },
                { 5, 1, 50 }
        };

        int[] a = getProfit(jobs);
        for (int e : a)
            System.out.print(e + " ");
        System.out.println();
    }
}
