class Solution {
    static class Node{
        int cost;
        long availability;
        Node(int cost,long availability){
            this.cost = cost;
            this.availability =availability;
        }
        
    }
        public static int maximumSaleItems(int[][] items, int budget) {


        /*
        How you can understand that whether a problem is of Knapsack or some greedy by their 
            absolute constraints

        */

        PriorityQueue<Node>o = new PriorityQueue<>((n1,n2)->{
            return n1.cost-n2.cost;
        });
        int min = Integer.MAX_VALUE;
        for(int i[]:items){
            min = Math.min(min,i[1]);
        }
    int[] countHCF = new int[items.length];
    Map<Integer,Integer> ob= new HashMap<>();
    for(int i =0 ;i<items.length ; i++){
        ob.merge(items[i][0],1,Integer::sum);
    }
    for(int i= 0 ;i<items.length ;i++){
        for(int j =i ; j<items.length ; j+=i+1){
            countHCF[i]+= ob.getOrDefault(j+1,0);
        }
    }
    for(int[] i : items){
        if(i[1]<2*min)
        {Node obj = new Node(i[1],countHCF[i[0]-1]-1);
        o.offer(obj);}
    }
    int ans= 0;
        while(!o.isEmpty()){
            Node obk = o.poll();
         int t=    Math.min((int)obk.availability,budget/obk.cost);
         ans+=t*2;
         budget-=t*obk.cost;
        }
        return ans+budget/min;
    }
}