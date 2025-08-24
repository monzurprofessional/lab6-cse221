import java.io.*;
import java.util.*;
public class A_L6 {
    static PrintWriter pw = new PrintWriter(System.out);
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws  Exception {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      int n = Integer.parseInt(st.nextToken());
      int m = Integer.parseInt(st.nextToken());
      ArrayList<Integer>[] graph= new ArrayList[n+1];
        for (int i = 0; i < graph.length ; i++) {
            graph[i]= new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int src =  Integer.parseInt(st.nextToken());
            int dest =  Integer.parseInt(st.nextToken());
            graph[src].add(dest);
        }
        boolean [] Cyclevisited= new boolean[graph.length];
        boolean [] recStack= new boolean[graph.length];

        boolean hasCycle=false;

        for (int i = 1; i < Cyclevisited.length; i++) {
            if(!Cyclevisited[i]){
                if(isCycle(graph, Cyclevisited, recStack,i)){
                      hasCycle=true;
                      break;
                 }
            }
        }

        if(hasCycle){
            pw.print(-1);
        } else{

        boolean [] visited= new boolean[graph.length];
        Stack<Integer> s = new Stack<>();
        for (int i = 1; i < visited.length; i++) {
            if(!visited[i]){
             dfs(graph, visited,s,i);
            }
        }
       // dfs(graph, visited,s,1);

        while (!s.isEmpty()){
            pw.print(s.pop()+" ");
        }
    }
    pw.flush();
        
    }
    static Boolean isCycle(ArrayList<Integer>[] graph, boolean [] visited,boolean [] recStack , int src){
        visited[src]=true;
        recStack[src]=true;

        for (int i = 0; i < graph[src].size(); i++) {
            int neighbour=graph[src].get(i);
            if(!visited[neighbour]){
                if(isCycle(graph, visited, recStack, neighbour)){
                    return true;
                }
            }else if(recStack[neighbour]){
                return true;
            }
        }
        recStack[src]=false;
        return false;
    }
    static void dfs( ArrayList<Integer>[] graph,  boolean [] visited,Stack<Integer> s, int src ){
        visited[src]=true;

        for (int i = 0; i < graph[src].size(); i++) {
            int neighbour=graph[src].get(i);
            if(!visited[neighbour]){
                dfs(graph, visited,s,neighbour);
            }
        }
        s.push(src);



    }
}