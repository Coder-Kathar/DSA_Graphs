import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

class pair1{
    char u,v;
    int w;
    pair1(char u,char v,int w){
        this.u = u;
        this.v = v;
        this.w = w;
    }
}
class Edge1{
    char v;
    int w;
    Edge1(char v,int w){
        this.v = v;
        this.w = w;
    }
}
public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Character,List<Edge1>> g = new HashMap<>();
        String n = sc.nextLine();
        for(char a:n.toCharArray()){
            g.putIfAbsent(a, new ArrayList<>());
        }
        while(true){
            String s = sc.nextLine();
            if(s.equals("null")) break;
            char[] arr = s.toCharArray();
            g.putIfAbsent(arr[0],new ArrayList<>());
            g.get(arr[0]).add(new Edge1(arr[1], (arr[2]-'0')));
        }
        prims(g,n.charAt(0));
        sc.close();
    }
    static void prims(HashMap<Character,List<Edge1>> adj,char v){
        HashMap<Character,Boolean> vis = new HashMap<>();
        PriorityQueue<pair1> pq = new PriorityQueue<>(Comparator.comparingInt(a->a.w));
        pq.offer(new pair1(v,'-', 0));
        int sum = 0;
        System.out.println("Selected Edges in MST : ");
        while(!pq.isEmpty()){
            pair1 curr = pq.poll();
            char u = curr.u;
            if(vis.getOrDefault(pq, false)) continue;
            vis.put(u,true);
            if(curr.v!='-'){
                System.out.println((char)(curr.v)+" - "+(char)(curr.u)+" with cost "+curr.w);
                sum+=curr.w;
            }
            if(!adj.get(u).isEmpty()){
                for(Edge1 nei:adj.get(u)){
                    if(!vis.getOrDefault(nei.v,false)){
                        pq.offer(new pair1(nei.v, u, nei.w));
                    }
                }
            }
        }
        System.out.println("Total Weight : "+sum);
    }
}