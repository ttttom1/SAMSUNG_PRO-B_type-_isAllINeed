import java.io.*;
import java.util.*;

public class Main {
    static final int NEG_INF = -1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();

        List<Integer> arr = new ArrayList<>();
        arr.add(0); // 1번 인덱스부터 쓰기 위한 더미 원소

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            arr.add(i, Integer.parseInt(st.nextToken()));
        }

        int sum = arr.stream()
                .skip(1)
                .limit(N)
                .mapToInt(Integer::intValue)
                .sum();
        int size = 2 * sum + 1;
        int offset = sum;

        // Please write your code here.
        int[] dp = new int[2 * sum + 1];
        Arrays.fill(dp, NEG_INF);
        dp[offset] = 0;

        for (int j = 1; j <= N; j++) {
            int[] next = Arrays.copyOf(dp, size);
            int val = arr.get(j);

            for (int idx = 0; idx < size; idx++) {
                if (dp[idx] == NEG_INF) {
                    continue;
                }

                int curA = dp[idx];
                int diff = idx - offset;

                // A에 넣는 경우: 차이 diff + val, A 합 curA + val
                int addAIdx = idx + val;
                if (addAIdx >= 0 && addAIdx < size) {
                    next[addAIdx] = Math.max(next[addAIdx], curA + val);
                }

                // B에 넣는 경우: 차이 diff - val, A 합 curA 유지
                int addBIdx = idx - val;
                if (addBIdx >= 0 && addBIdx < size) {
                    next[addBIdx] = Math.max(next[addBIdx], curA);
                }
            }

            dp = next;
        }

        sb.append(Math.max(0, dp[offset]));
        System.out.println(sb);
    }
}