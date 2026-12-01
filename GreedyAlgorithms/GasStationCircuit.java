class gasStation{
    public static int gas(int[] g, int[] c){
        if(g.length != c.length)return -1;
        int totalGas = 0, totalCost = 0, startIndex = 0;
        for(int gas:g)totalGas+=gas;
        for(int cost:c)totalCost+=cost;

        if(totalGas < totalCost) return -1;
       
       int totalFule=0;

       for(int i=0;i<g.length; i++){
            totalFule = totalFule + g[i] - c[i];
            if(totalFule < 0){
                startIndex = i+1;
                totalFule = 0;
            }
       }
       return startIndex;
    }
    public static void main(String[] args){
        int[] g = {5, 1, 2, 3, 4};
        int[] c = {4, 4, 1, 5, 1};
        System.out.println(gas(g,c));
    }
}