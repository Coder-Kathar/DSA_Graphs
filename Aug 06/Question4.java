import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Edge{
    int s,d,w;
    Edge(int s,int d,int w){
        this.s = s;
        this.d = d;
        this.w = w;
    }
}

class DisJointSet{
    int[] p;

    DisJointSet(int n){
        p = new int[n];
        for(int i=0;i<n;i++){
            p[i] = i;
        }
    }
    int find(int a){
        if(p[a]!=a){
            p[a] = find(p[a]);
        }
        return p[a];
    }
    boolean union(int a,int b){
        int rootA = find(a);
        int rootB = find(b);
        if(rootA==rootB){
            return false;
        }
        p[rootA] = rootB;
        return true;
    }
}

public class Question4 {
    public static void main(String[] args) {
        List<Edge> edges = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while(true){
            String s = sc.nextLine();
            if(s.equals("null")) break;
            char[] arr = s.toCharArray();
            edges.add(new Edge((arr[0]-'A'), (arr[1]-'A'), (arr[2]-'0')));

        }
        
        edges.sort(Comparator.comparing(e->e.w));
        DisJointSet ds = new DisJointSet(sc.nextInt());
        System.out.println("Source     Destination    Weight");
        int sum =0;
        for(Edge ed:edges ){
            if(ds.union(ed.s, ed.d)){
                sum+=ed.w;
                System.out.printf("   %c           %c            %d  %n", (char)(ed.s+'A'),(char)(ed.d+'A'),ed.w);
            }
        }
        sc.close();
        System.out.println("Total Weight : "+sum);
    }
}