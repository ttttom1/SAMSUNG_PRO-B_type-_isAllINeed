import java.io.*;
import java.util.*;

public class Main {
    static int N ;
    static int[] dp;

    static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        arr = new int[N];
        int totalSum = 0;
        st = new StringTokenizer(br.readLine());
        for (int i = 0 ; i < N;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            totalSum += arr[i];
        }

        int size = 2*totalSum + 1; 
        int offset = totalSum;

        dp = new int[size];
        
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[offset] = 0;
        for (int i = 0; i < N ;i++) {
            int currNum = arr[i];

            int[] nextDp = Arrays.copyOf(dp,size);

            for (int j = 0; j < size ; j++) {
                if (dp[j] == Integer.MIN_VALUE) { 
                    continue;
                }

                int currASum = dp[j];

                int ifAAddedIdx = j + currNum;
                nextDp[ifAAddedIdx]= Math.max(nextDp[ifAAddedIdx], currASum + currNum);

                int ifBAddedIdx =j - currNum;
                nextDp[ifBAddedIdx]= Math.max(nextDp[ifBAddedIdx], currASum);
            }
            dp = nextDp;
        }
        System.out.println(dp[offset]);
    }
}