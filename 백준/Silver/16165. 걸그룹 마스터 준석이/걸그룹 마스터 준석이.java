import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Map<String, String> map1 = new HashMap<>();
        Map<String, List<String>> map2 = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String group = br.readLine();
            int k = Integer.parseInt(br.readLine());
            map2.put(group, new ArrayList<>());
            while (k-- > 0) {
                String name = br.readLine();
                map1.put(name, group);
                map2.get(group).add(name);
            }

            Collections.sort(map2.get(group));
        }

        while (m-- > 0) {
            String s = br.readLine();
            int x = Integer.parseInt(br.readLine());
            if (x == 0) {
                for (String name : map2.get(s)) {
                    bw.write(name + "\n");
                }
            } else {
                bw.write(map1.get(s) + "\n");
            }
        }

        bw.flush();
    }
}
