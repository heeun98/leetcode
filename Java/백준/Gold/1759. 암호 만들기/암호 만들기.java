

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

    static int l;
    static List<String> result = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());


        l = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());


        st = new StringTokenizer(br.readLine());

        String[] words = new String[c];

        for (int i = 0; i < c; i++) words[i] = st.nextToken();


        Arrays.sort(words);

        dfs(0, words, "", 0);


        for (String name : result) {
            System.out.println(name);
        }
    }

    public static void dfs(int v, String[] words, String word, int idx) {
        if (v == l && canContains(word)) {
            result.add(word);
            return;
        }

        for (int i = idx; i < words.length; i++) {

            dfs(v + 1, words, word + words[i], i + 1);
        }

    }

    private static boolean canContains(String word) {

        int count1 = 0;
        int count2 = 0;
        for (char c : word.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count1++;
                continue;
            }
            count2++;
        }

        if (count1 >= 1 && count2 >= 2) return true;
        return false;
    }

    /**
     *
     *
     * a b c d e x
     *
     *
     *
     */
}
