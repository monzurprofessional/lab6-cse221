import java.beans.Visibility;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class D_L6 {
     static PrintWriter pw = new PrintWriter(System.out);
    @SuppressWarnings("unchecked")

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int n = Integer.parseInt(br.readLine());
      ArrayList<Integer>[]graph=new ArrayList[n+1];
      for (int i = 0; i < graph.length; i++) {
        graph[i]=new ArrayList<>();
      }
      StringTokenizer st;
      for (int i = 0; i < n-1; i++) {
        st = new StringTokenizer(br.readLine());
        int src = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());
        graph[src].add(dest);
        graph[dest].add(src);
      }
      int [] distance=new int[graph.length];
      Arrays.fill(distance, -1);


      int src = bfs(graph,distance, 1);
      Arrays.fill(distance, -1);
      int dest = bfs(graph, distance, src);
      pw.println(distance[dest]);
      pw.println(src+" "+dest);
      pw.flush();

    }
    static int bfs(ArrayList<Integer>[]graph, int [] distance,int src){
        Queue<Integer>q=new LinkedList<>();
        boolean [] visited = new boolean[graph.length];
        distance[src]=0;
        q.add(src);
        visited[src]=true;
        int x= src;

        while(!q.isEmpty()){
            int curr=q.remove();
            for (int i = 0; i < graph[curr].size(); i++) {
                int neighbour=graph[curr].get(i); ///mistake
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    distance[neighbour]=distance[curr]+1;
                    q.add(neighbour);
                    x=neighbour;
                }
            }
        }
        return x;

    }
    
}
