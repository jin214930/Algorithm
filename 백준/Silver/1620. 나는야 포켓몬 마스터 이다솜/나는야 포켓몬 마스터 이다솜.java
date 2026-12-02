import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Map<String, Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = br.readLine();
            map.put(name, i + 1);
            list.add(name);
        }

        while (m-- > 0) {
            String s = br.readLine();
            if (Character.isAlphabetic(s.charAt(0))) {
                bw.write(map.get(s) + "\n");
            } else {
                int x = Integer.parseInt(s);
                bw.write(list.get(x - 1) + "\n");
            }
        }

        bw.flush();
    }
}
