import java.util.*;
import java.io.*;

public class C_L6 {
    static PrintWriter pw = new PrintWriter(System.out);
     static boolean [][] visited;
     static int [][] distance;
     static int[]x={-2,-2,-1,1,2,2,-1,1};
     static int[]y={-1,1,2,2,1,-1,-2,-2};
         @SuppressWarnings("unchecked")
        
    public static void main(String[] args) throws Exception{
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         int n =Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x1=Integer.parseInt(st.nextToken());
        int y1=Integer.parseInt(st.nextToken());
        int x2=Integer.parseInt(st.nextToken());
        int y2=Integer.parseInt(st.nextToken());
        visited= new boolean[n+1][n+1];
        distance= new int[n+1][n+1];
        for (int i = 0; i < distance.length; i++) { // mistakee
            for (int j = 0; j < distance[0].length; j++) {
                 distance[i][j]=-1;
            }
          
        }
        //Arrays.fill(distance, -1);
        
        bfs(x1,y1,n); //mmistake

        pw.print(distance[x2][y2]);
        pw.flush();

        

        
    }
    static void bfs(int x1, int y1, int n){
        Queue<int[]>q= new LinkedList<>();
        q.add(new int[]{x1,y1});
        visited[x1][y1]=true;
        distance[x1][y1]=0;


        while(!q.isEmpty()){
            int [] curr = q.remove();
            int cx=curr[0];
            int cy=curr[1];
            for (int i = 0; i < x.length; i++) {
                int nx=cx+x[i];
                int ny=cy+y[i];
                if((nx>=1 && nx<=n)&&(ny>=1 && ny<=n)){
                    if(!visited[nx][ny]){
                        visited[nx][ny]=true;
                        distance[nx][ny]=distance[cx][cy]+1;
                        q.add(new int[]{nx,ny});
                    }
                }

            }


        }

    }
}
