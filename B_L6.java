import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.StringTokenizer;
import java.util.*;
import java.io.*;


public class B_L6 {
    static PrintWriter pw = new PrintWriter(System.out);
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception{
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
            graph[dest].add(src);
        }
         int [] colored=new int[graph.length];
           Arrays.fill(colored, -1);
           int max=0;
        for (int i = 1; i < colored.length; i++) {
            if(colored[i]==-1){
            int [] count = new int[2];
            isBipartite(graph, colored,count,i);
            max+=Math.max(count[0], count[1]);
            }
        }
        // int robot=0;
        // int human=0;
        // for (int i = 1; i < colored.length; i++) {
        //     if(colored[i]==0){
        //         robot++;
        //     }else if(colored[i]==1){
        //         human++;
        //     }
           
        // }
       // int max = Math.max(robot, human);
       
        pw.println(max);
        pw.flush();

    } 
    static void isBipartite( ArrayList<Integer>[] graph, int [] colored, int [] count,int src){
        Queue<Integer>q= new LinkedList<>();
        q.add(src);
        colored[src]=0;
       count[0]++;

        while(!q.isEmpty()){
            int curr=q.remove();
           
                for (int i = 0; i < graph[curr].size(); i++) {
                    int neighbour=graph[curr].get(i);
                    if(colored[neighbour]==-1){
                        if(colored[curr]==1){
                            colored[neighbour]=0; 
                            count[0]++;

                        }else{
                           colored[neighbour]=1;
                            count[1]++;

                        }
                        q.add(neighbour);
                    }
                }
            
        }

        

       
    }
}
