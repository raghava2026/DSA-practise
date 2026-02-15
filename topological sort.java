import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your =
        class should be named Main. */
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0)
        {
            ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
            int u=sc.nextInt();
            int v=sc.nextInt();
            for(int i=0;i<u;i++)
            {
                adj.add(new ArrayList<>());
            }
            for(int i=0;i<v;i++)
            {
                int a=sc.nextInt();
                int b=sc.nextInt();
            adj.get(a-1).add(b-1);
            }

            int in[]=new int[u];
            for(int i=0;i<u;i++)
            {
                for(int it:adj.get(i))
                {
                    in[it]++;
                }
            }
            PriorityQueue<Integer> q=new PriorityQueue<>();

            for(int i=0;i<u;i++)
            {
                if(in[i]==0)
                {
                    q.offer(i);
                }

            }
            ArrayList<Integer>res=new ArrayList<>();

            while(!q.isEmpty())
            {
                int d=q.poll();
                res.add(d);
                for(int it:adj.get(d))
                {
                    in[it]--;
                    if(in[it]==0)
                    {
                        q.add(it);
                    }
                }
            }

            for(int it:res)
            {
                System.out.print(it+1+" ");
            }
            System.out.println();
        }
    }
}