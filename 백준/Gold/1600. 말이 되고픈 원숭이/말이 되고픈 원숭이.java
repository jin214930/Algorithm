import java.io.*;
import java.util.*;

public class Main {
    static class Node {
        int y, x, k;

        public Node(int y, int x, int k) {
            this.y = y;
            this.x = x;
            this.k = k;
        }
    }

    static int[] dyM = { -1, 1, 0, 0 };
    static int[] dxM = { 0, 0, -1, 1 };
    static int[] dyH = { -1, -2, -2, -1, 1, 2, 2, 1 };
    static int[] dxH = { -2, -1, 1, 2, 2, 1, -1, -2 };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int k = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        int[][] a = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                a[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[][][] visited = new int[n][m][k + 1];
        Queue<Node> q = new LinkedList<>();
        visited[0][0][0] = 1;
        q.offer(new Node(0, 0, 0));

        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur.y == n - 1 && cur.x == m - 1) {
                bw.write((visited[cur.y][cur.x][cur.k] - 1) + "");
                bw.flush();
                return;
            }

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dyM[i];
                int nx = cur.x + dxM[i];
                if (ny < 0 || nx < 0 || ny >= n || nx >= m)
                    continue;
                if (a[ny][nx] == 1 || visited[ny][nx][cur.k] != 0)
                    continue;
                q.offer(new Node(ny, nx, cur.k));
                visited[ny][nx][cur.k] = visited[cur.y][cur.x][cur.k] + 1;
            }

            if (cur.k < k) {
                for (int i = 0; i < 8; i++) {
                    int ny = cur.y + dyH[i];
                    int nx = cur.x + dxH[i];
                    if (ny < 0 || nx < 0 || ny >= n || nx >= m)
                        continue;
                    if (a[ny][nx] == 1 || visited[ny][nx][cur.k + 1] != 0)
                        continue;
                    q.offer(new Node(ny, nx, cur.k + 1));
                    visited[ny][nx][cur.k + 1] = visited[cur.y][cur.x][cur.k] + 1;
                }
            }
        }

        bw.write("-1");

        bw.flush();
    }
}
