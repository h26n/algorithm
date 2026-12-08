import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[][] dp = new int[N+1][10];

        dp[1][0] = 1;
        dp[1][1] = 1;
        dp[1][2] = 1;
        dp[1][3] = 1;
        dp[1][4] = 1;
        dp[1][5] = 1;
        dp[1][6] = 1;
        dp[1][7] = 1;
        dp[1][8] = 1;
        dp[1][9] = 1;

        if(N == 1){
            System.out.println(10);
            return;
        }

        for(int i = 2; i <= N; i++){
            for(int j = 0; j < 10; j++){
                int sum = 0;
                for(int k = j; k < 10; k++){
                    sum += dp[i-1][k];
                }
                dp[i][j] = sum % 10007;
            }
        }
        int answer = 0;
        for(int i = 0; i < 10; i++){
            answer += dp[N][i];
        }
        System.out.println(answer % 10007);
    }
}