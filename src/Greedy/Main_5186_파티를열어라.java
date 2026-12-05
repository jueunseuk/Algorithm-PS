package Greedy;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main_5186_파티를열어라 {
	private static int n, c, l;
	private static int[][] resident;
	public static Car[] cars;

	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int T = Integer.parseInt(br.readLine());
        
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        for(int t = 0; t < T; t++) {
        	st = new StringTokenizer(br.readLine(), " ");
        	n = Integer.parseInt(st.nextToken());
        	c = Integer.parseInt(st.nextToken());
        	l = Integer.parseInt(st.nextToken());
        	
        	resident = new int[l][2];
        	cars = new Car[c];
        	
        	for(int i = 0; i < n; i++) {
        		st = new StringTokenizer(br.readLine(), " ");
        		int local = Integer.parseInt(st.nextToken())-1;
        		char drunk = st.nextToken().charAt(0);
        		resident[local][drunk == 'S' ? 0 : 1]++;
        	}
        	
        	for(int i = 0; i < c; i++) {
        		st = new StringTokenizer(br.readLine(), " ");
        		cars[i] = new Car(Integer.parseInt(st.nextToken())-1, Integer.parseInt(st.nextToken()));
        	}
        	
        	Arrays.sort(cars);
        	
        	int result = greedy();
        	
        	sb.append("Data Set ").append(t+1).append(":\n").append(result).append("\n");
        }

        System.out.println(sb.toString().trim());
	}

	private static int greedy() {
		for(Car car : cars) {
			if(resident[car.local][0] < 1) {
				continue;
			}
			
			resident[car.local][0]--;
			car.empty--;
			
			if(resident[car.local][1] >= car.empty) {
				resident[car.local][1] -= car.empty;
				car.empty = 0;
			} else {
				car.empty -= resident[car.local][1];
				resident[car.local][1] = 0;
			}
			
			if(car.empty == 0) {
				continue;
			}
			
			if(resident[car.local][0] >= car.empty) {
				resident[car.local][0] -= car.empty;
				car.empty = 0;
			} else {
				car.empty -= resident[car.local][0];
				resident[car.local][0] = 0;
			}
		}
		
		int result = 0;
		for(int[] r : resident) {
			result += r[0] + r[1];
		}
		return result;
	}

	private static class Car implements Comparable<Car> {
		int local;
		int empty;
		
		public Car(int local, int max) {
			this.local = local;
			this.empty = max;
		}

		@Override
		public int compareTo(Car o) {
			if(Integer.compare(this.local, o.local) == 0) {
				return Integer.compare(o.empty, this.empty);
			}
			return Integer.compare(this.local, o.local);
		}

		@Override
		public String toString() {
			return "[local=" + local + ", max=" + empty + "]";
		}
	}
}
