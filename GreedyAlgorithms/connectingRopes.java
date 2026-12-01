import java.util.*;

class rope{
    static int connectRopes(int[] a){
        if(a.length == 0 || a.length==1)return 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int e:a)pq.add(e);

        int totalCost = 0;

        while(pq.size()>1){
            int c = pq.poll();
            int d = pq.poll();

            int sum = c+d;

            totalCost += sum;

            pq.add(sum);
        }

        return totalCost;
        
    }
    public static void main(String[] args){
        int[] arr =  {2, 3, 4, 5, 6};
        System.out.println(connectRopes(arr));
    }
}