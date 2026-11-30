import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        List<Long> list = new ArrayList<>();
        while (list.size() < n) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            list.add(getReverseNum(st.nextToken()));
        }

        Collections.sort(list);

        for (long x : list) {
            bw.write(x + "\n");
        }

        bw.flush();
    }

    static long getReverseNum(String s) {
        return Long.parseLong(new StringBuilder(s).reverse().toString());
    }
}
