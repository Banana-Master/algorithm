import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            Queue<int[]> q = new ArrayDeque<>();
            int[] order = new int[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                int p = Integer.parseInt(st.nextToken());
                q.offer(new int[]{p, i});
                order[i] = p;
            }
            Arrays.sort(order);  // 오름차순이므로 뒤에서부터 사용

            int count = 0;
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                if (cur[0] < order[n - 1 - count]) {  // 더 중요한 문서가 남아 있음
                    q.offer(cur);
                } else {                              // 인쇄
                    count++;
                    if (cur[1] == m) {
                        sb.append(count).append('\n');
                        break;
                    }
                }
            }
        }
        System.out.print(sb);
    }
}