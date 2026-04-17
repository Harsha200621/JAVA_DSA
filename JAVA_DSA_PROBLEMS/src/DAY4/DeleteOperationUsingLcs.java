package DAY4;

public class DeleteOperationUsingLcs {

    public static int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        int lcs = dp[n][m];

        return n + m - 2 * lcs;
    }

    public static void main(String[] args) {
        String word1 = "sea";
        String word2 = "eat";

        System.out.println("Minimum deletions: " + minDistance(word1, word2));
    }
}