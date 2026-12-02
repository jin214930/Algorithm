import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int k = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());

        String[] a = new String[l];
        for (int i = 0; i < l; i++) {
            a[i] = br.readLine();
        }

        List<String> list = new ArrayList<>();
        Set<String> set = new HashSet<>();

        for (int i = l - 1; i >= 0; i--) {
            if (set.contains(a[i]))
                continue;
            set.add(a[i]);
            list.add(a[i]);
        }

        for (int i = list.size() - 1; i >= Math.max(0, list.size() - k); i--) {
            bw.write(list.get(i) + "\n");
        }

        bw.flush();
    }
}
