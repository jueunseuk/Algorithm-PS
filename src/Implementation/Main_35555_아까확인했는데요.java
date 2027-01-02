package Implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main_35555_아까확인했는데요 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Ref[] refs = new Ref[n];
        for(int i = 0; i < n; i++) {
            refs[i] = new Ref(i, 0);
        }

        int max = 0;
        int curr = 0;
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int op = Integer.parseInt(st.nextToken());
            int idx = Integer.parseInt(st.nextToken())-1;
            switch(op) {
                case 0: if(refs[idx].isOpen()) {
                            curr--;
                        }
                        refs[idx].revise();
                        break;
                default: if(refs[idx].check(op)) {
                            if(refs[idx].isOpen()) {
                                max = Math.max(max, ++curr);
                            }
                        }
                        break;
            }
        }

        System.out.println(max);
    }

    static class Ref {
        int idx;
        int check;

        public Ref(int idx, int check) {
            this.idx = idx;
            this.check = check;
        }

        public boolean check(int n) {
            if(this.check == 3) {
                return false;
            }
            check |= n;
            return true;
        }

        public void revise() {
            check = 0;
        }

        public boolean isOpen() {
            return check == 3;
        }
    }
}
