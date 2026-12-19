import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static int[] a;
    static boolean[] visited;
    static Set<List<Integer>> set = new LinkedHashSet<>();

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

        visited = new boolean[n];
        go(0, new ArrayList<>());

        for (List<Integer> tmp : set) {
            for (int x : tmp) {
                bw.write(x + " ");
            }
            bw.write("\n");
        }

        bw.flush();
    }

    static void go(int depth, List<Integer> tmp) {
        if (depth == m) {
            set.add(new ArrayList<>(tmp));
            return;
        }

        for (int i = 0; i < n; i++) {
            if (visited[i])
                continue;
            visited[i] = true;
            tmp.add(a[i]);
            go(depth + 1, tmp);
            visited[i] = false;
            tmp.remove(tmp.size() - 1);
        }
    }
}
