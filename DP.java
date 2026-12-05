import java.util.Arrays;

public class DP {

    // ---------- Shortest Common Supersequence (the string itself) ----------
    public static String shortestCommonSuperSequence(String X, String Y, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder st = new StringBuilder();
        int i = m;
        int j = n;

        while (i > 0 && j > 0) {
            if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                st.append(X.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                st.append(X.charAt(i - 1));
                i--;
            } else {
                st.append(Y.charAt(j - 1));
                j--;
            }
        }

        while (i > 0) {
            st.append(X.charAt(i - 1));
            i--;
        }

        while (j > 0) {
            st.append(Y.charAt(j - 1));
            j--;
        }

        return st.reverse().toString();
    }

    // ---------- Longest Palindromic Subsequence ----------
    public static int palindromeSubsequence(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return itCommonSubSequence(str, reversed, str.length(), reversed.length());
    }

    // ---------- LeetCode style LCS ----------
    static class Solution {
        public int longestCommonSubsequence(String text1, String text2) {
            int m = text1.length();
            int n = text2.length();
            int[][] dp = new int[m + 1][n + 1];

            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                        dp[i][j] = 1 + dp[i - 1][j - 1];
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
            return dp[m][n];
        }
    }

    // ---------- Length of Shortest Common Supersequence ----------
    public static int shortestCommonSubsequence(String X, String Y, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return (m + n) - dp[m][n];
    }

    // ---------- Longest Common Substring ----------
    public static int commonSubString(String X, String Y, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        int best = 0;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    best = Math.max(best, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        return best;
    }

    // ---------- Print the LCS ----------
    public static String stitCommonSubSequence(String X, String Y, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder st = new StringBuilder();
        int i = m;
        int j = n;

        while (i > 0 && j > 0) {
            if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                st.append(X.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return st.reverse().toString();
    }

    // ---------- LCS length (bottom-up) ----------
    public static int itCommonSubSequence(String X, String Y, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    // ---------- LCS length (top-down memoization) ----------
    public static int commonSubSequence(String X, String Y, int m, int n) {
        int[][] memo = new int[m + 1][n + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return lcsMemo(X, Y, m, n, memo);
    }

    private static int lcsMemo(String X, String Y, int m, int n, int[][] memo) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (memo[m][n] != -1) {
            return memo[m][n];
        }

        if (X.charAt(m - 1) == Y.charAt(n - 1)) {
            memo[m][n] = 1 + lcsMemo(X, Y, m - 1, n - 1, memo);
        } else {
            memo[m][n] = Math.max(lcsMemo(X, Y, m - 1, n, memo),
                                  lcsMemo(X, Y, m, n - 1, memo));
        }
        return memo[m][n];
    }

    // ---------- Coin Change: number of ways ----------
    public static int coinChange(int[] coin, int sum, int n) {
        int[][] dp = new int[n + 1][sum + 1];

        // one way to make sum 0 (pick nothing); zero ways with no coins for sum > 0
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                if (coin[i - 1] <= j) {
                    dp[i][j] = dp[i][j - coin[i - 1]] + dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][sum];
    }

    // ---------- Minimum Subset Sum Difference ----------
    public static int minDifference(int[] arr) {
        int n = arr.length;

        int range = 0;
        for (int num : arr) {
            range += num;
        }

        boolean[][] dp = new boolean[n + 1][range + 1];

        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= range; j++) {
                if (arr[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j - arr[i - 1]] || dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        int minDiff = Integer.MAX_VALUE;
        for (int j = 0; j <= range / 2; j++) {
            if (dp[n][j]) {
                minDiff = Math.min(minDiff, (range - j) - j);
            }
        }
        return minDiff;
    }

    // ---------- Count subsets with given sum (recursive) ----------
    public static int countSubsetSum(int[] arr, int sum, int n) {
        if (n == 0) {
            return sum == 0 ? 1 : 0;
        }

        if (arr[n - 1] <= sum) {
            return countSubsetSum(arr, sum - arr[n - 1], n - 1)
                 + countSubsetSum(arr, sum, n - 1);
        } else {
            return countSubsetSum(arr, sum, n - 1);
        }
    }

    // ---------- Equal Sum Partition ----------
    public static boolean equalSumPartitionProblem(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        if (sum % 2 != 0) {
            return false;
        }
        return subsetSum(arr, sum / 2, n);
    }

    public static boolean subsetSum(int[] arr, int W, int n) {
        if (W == 0) {
            return true;
        }
        if (n == 0) {
            return false;
        }
        if (arr[n - 1] <= W) {
            return subsetSum(arr, W - arr[n - 1], n - 1) || subsetSum(arr, W, n - 1);
        } else {
            return subsetSum(arr, W, n - 1);
        }
    }

    // ---------- 0/1 Knapsack (top-down memoization) ----------
    public static int knapSack(int[] wt, int[] val, int W, int n) {
        int[][] memo = new int[n + 1][W + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return knapSackMemo(wt, val, W, n, memo);
    }

    public static int knapSack(int[] wt, int[] val, int W, int n) {

    int[][] dp = new int[n + 1][W + 1];

    // Initialize base cases
    for (int i = 0; i <= n; i++) {
        for (int j = 0; j <= W; j++) {

            if (i == 0 || j == 0) {
                dp[i][j] = 0;
            }
        }
    }

    // Build the DP table
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= W; j++) {

            if (wt[i - 1] <= j) {

                dp[i][j] = Math.max(
                    val[i - 1] + dp[i - 1][j - wt[i - 1]],
                    dp[i - 1][j]
                );

            } else {

                dp[i][j] = dp[i - 1][j];
            }
        }
    }

    return dp[n][W];
}

    private static int knapSackMemo(int[] wt, int[] val, int W, int n, int[][] memo) {
        if (n == 0 || W == 0) {
            return 0;
        }
        if (memo[n][W] != -1) {
            return memo[n][W];
        }

        if (wt[n - 1] <= W) {
            memo[n][W] = Math.max(
                    val[n - 1] + knapSackMemo(wt, val, W - wt[n - 1], n - 1, memo),
                    knapSackMemo(wt, val, W, n - 1, memo));
        } else {
            memo[n][W] = knapSackMemo(wt, val, W, n - 1, memo);
        }
        return memo[n][W];
    }

    // ---------- Fibonacci (memoized) ----------
    public static int dpFib(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return fibMemo(n, memo);
    }

    private static int fibMemo(int n, int[] memo) {
        if (n <= 2) {
            return 1;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        System.out.println("Knapsack (expect 9): " + knapSack(wt, val, 7, wt.length));

        String a = "AGGTAB", b = "GXTXAYB";
        String scs = shortestCommonSuperSequence(a, b, a.length(), b.length());
        System.out.println("SCS string: " + scs + " (length " + scs.length() + ", expect 9)");
        System.out.println("SCS length (expect 9): " + shortestCommonSubsequence(a, b, a.length(), b.length()));
        System.out.println("LCS string (expect GTAB): " + stitCommonSubSequence(a, b, a.length(), b.length()));
        System.out.println("LCS iterative (expect 4): " + itCommonSubSequence(a, b, a.length(), b.length()));
        System.out.println("LCS memo (expect 4): " + commonSubSequence(a, b, a.length(), b.length()));
        System.out.println("LCS LeetCode (expect 4): " + new Solution().longestCommonSubsequence(a, b));
        System.out.println("Palindromic subseq of agbcba (expect 5): " + palindromeSubsequence("agbcba"));
        System.out.println("Common substring (expect 4): " + commonSubString("abcdxyz", "xyzabcd", 7, 7));
        System.out.println("Coin change {1,2,3}, 4 (expect 4): " + coinChange(new int[]{1, 2, 3}, 4, 3));
        System.out.println("Min diff {1,6,11,5} (expect 1): " + minDifference(new int[]{1, 6, 11, 5}));
        System.out.println("Count subsets sum 10 (expect 3): " + countSubsetSum(new int[]{2, 3, 5, 6, 8, 10}, 10, 6));
        System.out.println("Equal partition {1,5,11,5} (expect true): " + equalSumPartitionProblem(new int[]{1, 5, 11, 5}, 4));
        System.out.println("Fib(10) (expect 55): " + dpFib(10));
    }
}
