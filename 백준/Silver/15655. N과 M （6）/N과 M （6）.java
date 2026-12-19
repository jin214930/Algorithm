import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static int[] a, b;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        a = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(a);

        b = new int[m];
        go(0, 0);

        bw.write(sb.toString());

        bw.flush();
    }

    static void go(int depth, int idx) {
        if (depth == m) {
            for (int i = 0; i < m; i++) {
                sb.append(b[i] + " ");
            }
            sb.append("\n");
            return;
        }

        for (int i = idx; i < n; i++) {
            b[depth] = a[i];
            go(depth + 1, i + 1);
        }
    }
}
