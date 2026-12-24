package Graph.BFS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main_14217_그래프탐색 {
    static int n, m;
    static List<List<Integer>> list = new ArrayList<>();
    static int[] dist;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        for(int i = 0; i <= n; i++) {
            list.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            list.get(start).add(end);
            list.get(end).add(start);
        }

        int query = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int q = 0; q < query; q++) {
            st = new StringTokenizer(br.readLine(), " ");
            int op = Integer.parseInt(st.nextToken());
            Integer start = Integer.parseInt(st.nextToken());
            Integer end = Integer.parseInt(st.nextToken());

            if(op == 1) {
                list.get(start).add(end);
                list.get(end).add(start);
            } else {
                list.get(start).remove(end);
                list.get(end).remove(start);
            }

            bfs();

            for(int i = 1; i <= n; i++) {
                sb.append(dist[i]).append(" ");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append('\n');
        }

        System.out.println(sb.toString().trim());
    }

    private static void bfs() {
        Queue<int[]> q = new ArrayDeque<>();
        dist = new int[n+1];
        Arrays.fill(dist, -1);

        q.offer(new int[]{1, 0});
        dist[1] = 0;

        while(!q.isEmpty()) {
            int[] poll = q.poll();

            for(int out : list.get(poll[0])) {
                if(dist[out] == -1) {
                    dist[out] = poll[1] + 1;
                    q.offer(new int[]{out, dist[out]});
                }
            }
        }
    }
}
