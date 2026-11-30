import java.io.*;
import java.util.*;

public class Main {
    static class Student {
        String name;
        int k, e, m;

        public Student(String name, int k, int e, int m) {
            this.name = name;
            this.k = k;
            this.e = e;
            this.m = m;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String name = st.nextToken();
            int k = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            students[i] = new Student(name, k, e, m);
        }

        Arrays.sort(students, (s1, s2) -> {
            if (s2.k == s1.k) {
                if (s1.e == s2.e) {
                    if (s1.m == s2.m) {
                        return s1.name.compareTo(s2.name);
                    }
                    return s2.m - s1.m;
                }
                return s1.e - s2.e;
            }
            return s2.k - s1.k;
        });

        for (Student student : students) {
            bw.write(student.name + "\n");
        }

        bw.flush();
    }
}
