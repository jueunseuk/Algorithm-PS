package DataStructure;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main_5464_주차장 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Park[] parks = new Park[n + 1];
        for (int i = 1; i <= n; i++) {
            parks[i] = new Park(i, Integer.parseInt(br.readLine()));
        }

        Car[] cars = new Car[m + 1];
        for (int i = 1; i <= m; i++) {
            cars[i] = new Car(i, Integer.parseInt(br.readLine()));
        }

        long result = 0;
        int curr = 0;
        Queue<Car> wait = new ArrayDeque<>();

        for (int i = 0; i < 2 * m; i++) {
            int op = Integer.parseInt(br.readLine());

            if (op > 0) {
                Car incoming = cars[op];
                if (curr < n) {
                    for (int j = 1; j <= n; j++) {
                        if (parks[j].isEmpty()) {
                            parks[j].park(incoming);
                            result += parks[j].calc();
                            curr++;
                            break;
                        }
                    }
                } else {
                    wait.offer(incoming);
                }
            } else {
                Car leaving = cars[-op];
                Park freed = parks[leaving.parkingIdx];
                freed.leave();
                curr--;

                if (!wait.isEmpty()) {
                    Car next = wait.poll();
                    freed.park(next);
                    result += freed.calc();
                    curr++;
                }
            }
        }

        System.out.println(result);
    }

    static class Car {
        int idx;
        int w;
        int parkingIdx;

        public Car(int idx, int w) {
            this.idx = idx;
            this.w = w;
            this.parkingIdx = 0;
        }
    }

    static class Park {
        int idx;
        int fee;
        Car car;

        public Park(int idx, int fee) {
            this.idx = idx;
            this.fee = fee;
            this.car = null;
        }

        public void park(Car car) {
            this.car = car;
            car.parkingIdx = idx;
        }

        public void leave() {
            this.car.parkingIdx = 0;
            this.car = null;
        }

        public boolean isEmpty() {
            return car == null;
        }

        public long calc() {
            if (isEmpty()) {
                return 0;
            }
            return (long) car.w * fee;
        }
    }
}