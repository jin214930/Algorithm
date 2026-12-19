import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static int[] a;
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

        go(new ArrayList<>(), 0);

        for (List<Integer> tmp : set) {
            for (int x : tmp) {
                bw.write(x + " ");
            }
            bw.write("\n");
        }

        bw.flush();
    }

    static void go(List<Integer> tmp, int idx) {
        if (tmp.size() == m) {
            set.add(new ArrayList<>(tmp));
            return;
        }

        for (int i = idx; i < n; i++) {
            tmp.add(a[i]);
            go(tmp, i);
            tmp.remove(tmp.size() - 1);
        }
    }
}
