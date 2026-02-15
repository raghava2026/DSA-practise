class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        List<Integer> result= new ArrayList<>();
        if(n==1){
            result.add(0);
            return result;
        }

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());


        }
        int e=edges[0].length;
        int degree[]=new int[n];

        
            for(int edg[]:edges)
            {
                adj.get(edg[0]).add(edg[1]);

                adj.get(edg[1]).add(edg[0]);
                degree[edg[0]]++;
                degree[edg[1]]++;
            }
        

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++)
        {
            if(degree[i]==1)
            {
                q.offer(i);
            }
        }
        int remaing=n;

        while(remaing>2)
        {
            int d=q.size();
            remaing-=d;
            for(int i=0;i<d;i++)
            {
                int dd=q.poll();

                for(int it:adj.get(dd))
                {
                    degree[it]--;
                    if(degree[it]==1)
                    {
                        q.offer(it);
                    }

                }

            }
            
        }

        result.addAll(q);
        return result;
        
    }
}