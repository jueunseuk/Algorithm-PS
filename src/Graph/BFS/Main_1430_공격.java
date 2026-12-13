package Graph.BFS;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main_1430_공격 {
    static int n, r, d, targetX, targetY;
    static List<Castle> castles = new ArrayList<>();
    static List<List<Castle>> list = new ArrayList<>();
    static Set<Castle> inner = new HashSet<>();
    static boolean[] visit;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        n = Integer.parseInt(st.nextToken());
        r = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());
        targetX = Integer.parseInt(st.nextToken());
        targetY = Integer.parseInt(st.nextToken());

        for(int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            castles.add(
                    new Castle(
                            i,
                            Integer.parseInt(st.nextToken()),
                            Integer.parseInt(st.nextToken()),
                            d
                    )
            );
        }

        getInnerCastle();
        getAdjacency();

        for(Castle c : castles) {
            if(!inner.contains(c)) {
                c.energy = bfs(c);
            }
        }

        double sum = 0f;
        for(Castle c : castles) {
            if(c.energy > 0) {
                sum += c.energy;
            }
        }

        System.out.println(sum);
    }

    private static double bfs(Castle c) {
        Queue<Castle> q = new LinkedList<>();
        visit = new boolean[n];

        q.add(c);
        visit[c.idx] = true;

        while(!q.isEmpty()) {
            Castle poll = q.poll();

            if(inner.contains(poll)) {
                return poll.energy;
            }

            if(poll.energy < 0.001) {
                continue;
            }

            for(Castle out : list.get(poll.idx)) {
                if(!visit[out.idx]) {
                    q.offer(new Castle(out.idx, out.x, out.y, poll.energy / 2.0));
                    visit[out.idx] = true;
                }
            }
        }

        return -1;
    }

    private static void getAdjacency() {
        for(int i = 0; i < n; i++) {
            Castle first = castles.get(i);
            for(int j = i+1; j < n; j++) {
                Castle second = castles.get(j);
                if(getDistance(first.x, first.y, second.x, second.y) <= r) {
                    list.get(first.idx).add(second);
                    list.get(second.idx).add(first);
                }
            }
        }
    }

    private static void getInnerCastle() {
        for(Castle c : castles) {
            if(getDistance(targetX, targetY, c.x, c.y) <= r) {
                inner.add(c);
            }
        }
    }

    private static double getDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    static class Castle {
        int idx;
        int x;
        int y;
        double energy;

        public Castle(int idx, int x, int y, double energy) {
            if(idx < 0) {
                throw new IllegalArgumentException("Invalid Index");
            }
            this.idx = idx;
            this.x = x;
            this.y = y;
            this.energy = energy;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Castle castle = (Castle) o;
            return idx == castle.idx;
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(idx);
        }
    }
}
