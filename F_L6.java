import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;
import javax.print.attribute.standard.PrintQuality;

public class F_L6 {
    static PrintWriter pw = new PrintWriter(System.out);
    static int [] distance;
    //static boolean [] visited;
        @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      int n = Integer.parseInt(st.nextToken());
      int m = Integer.parseInt(st.nextToken());
      int s = Integer.parseInt(st.nextToken());
      int q = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] graph= new ArrayList[n+1];
         for (int i = 0; i < graph.length ; i++) {
            graph[i]= new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int src =  Integer.parseInt(st.nextToken());
            int dest =  Integer.parseInt(st.nextToken());
            graph[src].add(dest);
            graph[dest].add(src);
        }
         st = new StringTokenizer(br.readLine());
         int [] src =new int[s];
        for (int i = 0; i < s; i++) {
            src[i]= Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        int [] dest =new int[q];
        for (int i = 0; i < q; i++) {
            dest[i]= Integer.parseInt(st.nextToken());
        }

       distance=new int[graph.length];

       
       Arrays.fill(distance, -1);
       bfs(graph, src);
       for (int i = 0; i < dest.length; i++) {
         int d = dest[i];
         pw.print(distance[d]+" ");
       }
       pw.flush();

       
        

        

    }
    static void bfs( ArrayList<Integer>[] graph, int [] sources){
        Queue<Integer>q = new LinkedList<>();
        //boolean [] visited = new boolean[graph.length];
        for (int i = 0; i < sources.length; i++) {
            distance[sources[i]]=0;
            q.add(sources[i]);
        }

        while(!q.isEmpty()){
            int curr = q.remove();
            for (int i = 0; i < graph[curr].size(); i++) {
                int neighbour= graph[curr].get(i);
                if(distance[neighbour]==-1){
                    distance[neighbour]=distance[curr]+1;
                    q.add(neighbour);
                }
            }
        }
        
    }
    
    
}
