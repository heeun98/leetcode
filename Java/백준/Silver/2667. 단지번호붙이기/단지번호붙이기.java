

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    private static int[] dx = {1, -1, 0, 0};
    private static int[] dy = {0, 0, 1, -1};
    private static int[][] gr;
    private static boolean[][] visit;
    private static int n;

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        n = Integer.parseInt(br.readLine());
        gr = new int[n][n];
        visit = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < n; j++) {
                gr[i][j] = line.charAt(j) - '0';
            }
        }


        List<Integer> result = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (gr[i][j] == 1 && !visit[i][j]) {
                    count++;
                    result.add(bfs(i, j));
                }
            }
        }

        System.out.println(count);

        Collections.sort(result);
        for (int num : result) {
            System.out.println(num);
        }





    }

    private static int bfs(int x, int y) {


        Queue<int[]> que = new LinkedList<>();
        visit[x][y] = true;
        que.offer(new int[]{x, y});
        int cnt = 0;

        while (!que.isEmpty()) {

            int size = que.size();

            for (int i= 0; i < size; i++) {

                int[] poll = que.poll();
                cnt++;
                int cx = poll[0];
                int cy = poll[1];

                for (int j = 0; j < 4; j++) {
                    int nx = cx + dx[j];
                    int ny = cy + dy[j];


                    if (nx < 0 || nx >= n || ny < 0 || ny >= n) continue;
                    if (gr[nx][ny] == 0) continue;
                    if (visit[nx][ny]) continue;


                    visit[nx][ny] = true;
                    que.offer(new int[]{nx, ny});

                }


            }
        }


        return cnt;

    }
}
