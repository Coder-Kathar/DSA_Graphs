import java.util.*;
class Pair
{
    int v,p,w;
    Pair(int v, int p, int w)
    {
        this.v = v;
        this.p = p;
        this.w = w;
    }  
}
class Prims
{
    public void prim(List<List<int[]>> g, int V)
    {
        boolean[] visited = new boolean[V];
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.w));
        pq.offer(new Pair(0, -1, 0));
        int sum = 0;
        System.out.println("Edges of Minimum Spanning Tree");
        while(!pq.isEmpty())
        {
            Pair curr = pq.poll();
            if(visited[curr.v])
                continue;
            visited[curr.v] = true;
            if(curr.p != -1)
            {
                char src = (char) (curr.p + 'A');
                char des = (char) (curr.v + 'A');
                System.out.println(src + " - " + des + "(Weight: " + curr.w + ")");
                sum += curr.w;
            }
            for(int[] neigh : g.get(curr.v))
            {
                if(!visited[neigh[0]])
                {
                    pq.offer(new Pair(neigh[0],curr.v,neigh[1]));
                }
            }
            System.out.println("Total cost of MST: " + sum);
        }
    }
}
public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Prims p = new Prims();
        String s = sc.nextLine();
        String[] arr = s.split(",");
        int[] vertices = new int[arr.length];
        for(int i=0;i<vertices.length;i++)
        {
            vertices[i] = arr[i].charAt(0) - 'A';
        }
        int V = arr.length;
        List<List<int[]>> g = new ArrayList<>();
        for(int i=0;i<V;i++)
        {
            g.add(new ArrayList<>());
        }
        while(true)
        {
            String conn = sc.nextLine();
            if(conn.equals("-1"))
                break;
            else
            {
                int src = conn.charAt(0) - 'A';
                int des = conn.charAt(2) - 'A';
                int wei = conn.charAt(5) - '0';
                g.get(src).add(new int[]{des,wei});
            }
        }
        p.prim(g, V);
        sc.close();
    }
}
