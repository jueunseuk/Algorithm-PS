package PrefixSum;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main_28449_누가이길까 {

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n1 = Integer.parseInt(st.nextToken());
        int n2 = Integer.parseInt(st.nextToken());
        
        List<Member> members = new ArrayList<>();
        st = new StringTokenizer(br.readLine(), " ");
        for(int i = 0; i < n1; i++) {
        	members.add(new Member(1, Integer.parseInt(st.nextToken())));
        }
        
        st = new StringTokenizer(br.readLine(), " ");
        for(int i = 0; i < n2; i++) {
        	members.add(new Member(2, Integer.parseInt(st.nextToken())));
        }
        
        members.sort(null);

        int size = members.size();
        int[][] sum = new int[size + 1][2];

        for (int i = 0; i < size; i++) {
            sum[i + 1][0] = sum[i][0];
            sum[i + 1][1] = sum[i][1];
            sum[i + 1][members.get(i).team - 1]++;
        }

        long hiWin = 0;
        long arcWin = 0;
        int start = 0;
        for (int i = 0; i < size; i++) {
            if (i > 0 && members.get(i).level != members.get(i - 1).level) {
                start = i;
            }

            if (members.get(i).team == 1) {
                hiWin += sum[start][1];
            } else {
                arcWin += sum[start][0];
            }
        }

        long draw = (long) n1 * n2 - hiWin - arcWin;
        System.out.println(hiWin + " " + arcWin + " " + draw);
	}
	
	public static class Member implements Comparable<Member> {
		int team;
		int level;
		
		public Member(int team, int level) {
			this.team = team;
			this.level = level;
		}

		@Override
		public int compareTo(Member o) {
			return this.level - o.level;
		}

		@Override
		public String toString() {
			return "team=" + team + ", level=" + level + "\n";
		}
	}
}