import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());

        Map<Long, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            long x = Long.parseLong(br.readLine());
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        long ans = 0;
        int cnt = 0;

        for (long x : map.keySet()) {
            int value = map.get(x);
            if (value > cnt) {
                cnt = value;
                ans = x;
            } else if (value == cnt && x < ans) {
                ans = x;
            }
        }

        bw.write(ans + "");

        bw.flush();
    }
}
