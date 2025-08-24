
import java.io.*;
import java.util.*;

public class E_L6 {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        String[] words = new String[N];
        for (int i = 0; i < N; i++) {
            words[i] = br.readLine().trim();
        }

      
        ArrayList<Integer>[] graph = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            graph[i] = new ArrayList<>();
        }
        int[] indegree = new int[26];
        boolean[] exists = new boolean[26];

        
        for (int i = 0; i < N; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                char c = word.charAt(j);
                exists[c - 'a'] = true;
            }
        }

       
        boolean valid = true;
        for (int i = 0; i < N - 1; i++) {
            String word1 = words[i];
            String word2 = words[i + 1];
            int len1 = word1.length();
            int len2 = word2.length();
            int minLen = Math.min(len1, len2);
            boolean foundDifference = false;
            
            for (int j = 0; j < minLen; j++) {
                char c1 = word1.charAt(j);
                char c2 = word2.charAt(j);
                if (c1 != c2) {
                    int u = c1 - 'a';
                    int v = c2 - 'a';
                    graph[u].add(v);
                    indegree[v]++;
                    foundDifference = true;
                    break;
                }
            }
            
            if (!foundDifference && len1 > len2) {
                valid = false;
                break;
            }
        }

        if (!valid) {
            System.out.println(-1);
            return;
        }

  
        String result = topologicalSort(graph, indegree, exists);
        System.out.println(result);
    }

    private static String topologicalSort(ArrayList<Integer>[] graph, int[] indegree, boolean[] exists) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < 26; i++) {
            if (exists[i] && indegree[i] == 0) {
                pq.add(i);
            }
        }

        String result = "";
        int count = 0;
        int totalExists = 0;
        
        for (int i = 0; i < 26; i++) {
            if (exists[i]) {
                totalExists++;
            }
        }

        while (!pq.isEmpty()) {
            int u = pq.poll();
            result += (char) (u + 'a');
            count++;
            
            for (int i = 0; i < graph[u].size(); i++) {
                int v = graph[u].get(i);
                indegree[v]--;
                if (indegree[v] == 0) {
                    pq.add(v);
                }
            }
        }

        if (count == totalExists) {
            return result;
        } else {
            return "-1";
        }
    }
}