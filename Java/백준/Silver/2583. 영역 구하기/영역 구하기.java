

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int[][] ar;
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};
    static int m ,n;

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());


        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());


        ar = new int[m][n];


        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            bfs(x1, y1, x2, y2);
        }
        

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (ar[i][j] == 0) {
                    result.add(count(i, j));
                }
            }
        }


        System.out.println(result.size());
        Collections.sort(result);
        StringBuilder sb = new StringBuilder();
        for (int a : result) {
            sb.append(a).append(' ');
        }
        System.out.println(sb.toString().trim());

    }

    public static int count(int y, int x) {

        int count = 0;
        Queue<int[]> que = new LinkedList<>();
        que.add(new int[]{x, y});
        ar[y][x] = 1;

        while (!que.isEmpty()) {
            int size = que.size();

            for (int i = 0; i < size; i++) {
                int[] poll = que.poll();
                count++;
                int cx = poll[0];
                int cy = poll[1];

                for (int j = 0; j < 4; j++) {

                    int nx = cx + dx[j];
                    int ny = cy + dy[j];

                    if (nx < 0 || nx >= n || ny < 0 || ny >= m) continue;

                    if (ar[ny][nx] == 1) continue;

                    ar[ny][nx] = 1;
                    que.offer(new int[]{nx, ny});
                }

                
            }
        }

        return count;
    }


    public static void bfs(int x1, int y1, int x2, int y2) {
        ar[y1][x1] = 1;
        Queue<int[]> que = new LinkedList<>();
        que.offer(new int[]{x1, y1});  // {x, y} 순서로 저장
        boolean[][] visit = new boolean[m][n];
        visit[y1][x1] = true;

        while (!que.isEmpty()) {
            int[] poll = que.poll();
            int cx = poll[0];
            int cy = poll[1];

            for (int i = 0; i < 4; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx < x1 || nx >= x2 || ny < y1 || ny >= y2) continue;
                if (visit[ny][nx]) continue;

                ar[ny][nx] = 1;
                visit[ny][nx] = true;
                que.offer(new int[]{nx, ny});
            }
        }
    }
}
