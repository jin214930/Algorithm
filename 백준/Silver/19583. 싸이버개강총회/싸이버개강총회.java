import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = timeToInt(st.nextToken());
        int e = timeToInt(st.nextToken());
        int q = timeToInt(st.nextToken());

        Set<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();

        String p;
        while ((p = br.readLine()) != null) {
            st = new StringTokenizer(p);
            int t = timeToInt(st.nextToken());
            String name = st.nextToken();

            if (t <= s) {
                set1.add(name);
            } else if (t >= e && t <= q) {
                set2.add(name);
            }
        }

        int ans = 0;
        for (String name : set1) {
            if (set2.contains(name)) {
                ans++;
            }
        }

        bw.write(ans + "\n");

        bw.flush();
    }

    static int timeToInt(String s) {
        String h = s.substring(0, 2);
        String m = s.substring(3);
        return Integer.parseInt(h) * 60 + Integer.parseInt(m);
    }
}
