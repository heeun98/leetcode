

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {

    private static Set<Character> set = new HashSet<>();
    private static int[] dr = {1, -1, 0, 0};
    private static int[] dc = {0, 0, 1, -1};
    private static boolean[][] visit;
    private static int r;
    private static int c;
    private static int result = -1;

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());


        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());


        char[][] gr = new char[r][c];
        visit = new boolean[r][c];

        for (int i = 0; i < r; i++) {
            String s = br.readLine();
            char[] charArray = s.toCharArray();
            for (int j = 0; j < charArray.length; j++) {
                gr[i][j] = charArray[j];
            }
        }

        set.add(gr[0][0]);
        visit[0][0] = true;

        dfs(0, gr, 0, 0);

        System.out.println(result + 1);

    }

    public static void dfs(int v, char[][] gr, int cr, int cc) {


        result = Math.max(result, v);


        for (int i = 0; i < 4; i++) {

            int nr = cr + dr[i];
            int nc = cc + dc[i];

            if (nr < 0 || nr >= r || nc < 0 || nc >= c) continue;
            if (set.contains(gr[nr][nc])) continue;
            if (visit[nr][nc]) continue;
            set.add(gr[nr][nc]);
            visit[nr][nc] = true;
            dfs(v + 1, gr, cr + dr[i], cc + dc[i]);
            set.remove(gr[nr][nc]);
            visit[nr][nc] = false;
        }
    }
}
