import java.io.*;
import java.util.*;

public class Main {
    static class Member {
        int age, idx;
        String name;

        public Member(int age, String name, int idx) {
            this.age = age;
            this.name = name;
            this.idx = idx;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        Member[] members = new Member[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int age = Integer.parseInt(st.nextToken());
            String name = st.nextToken();
            members[i] = new Member(age, name, i);
        }

        Arrays.sort(members, (m1, m2) -> {
            if (m1.age == m2.age) {
                return m1.idx - m2.idx;
            }

            return m1.age - m2.age;
        });

        for (int i = 0; i < n; i++) {
            bw.write(members[i].age + " " + members[i].name + "\n");
        }

        bw.flush();
    }
}
