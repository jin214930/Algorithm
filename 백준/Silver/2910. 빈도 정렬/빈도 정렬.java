import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        Map<Integer, Integer> cnt = new HashMap<>();
        Map<Integer, Integer> appear = new HashMap<>();

        List<Integer> list = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(st.nextToken());
            list.add(x);
            cnt.put(x, cnt.getOrDefault(x, 0) + 1);
            if (!appear.containsKey(x)) {
                appear.put(x, i);
            }
        }

        Collections.sort(list, (x1, x2) -> {
            if (cnt.get(x1).equals(cnt.get(x2))) {
                return appear.get(x1) - appear.get(x2);
            }

            return cnt.get(x2) - cnt.get(x1);
        });

        for (int x : list) {
            bw.write(x + " ");
        }

        bw.flush();
    }
}
