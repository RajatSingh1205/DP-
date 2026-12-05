import java.util.Arrays;
import java.util.List;

public class MCM {

    // ---------- Word Break ----------
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (String word : wordDict) {
                int len = word.length();
                if (i >= len && dp[i - len] && s.startsWith(word, i - len)) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }

    // ---------- Egg Dropping ----------
    public int eggDropping(int e, int f) {
        int[][] memo = new int[e + 1][f + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return eggDroppingMemo(e, f, memo);
    }

    private int eggDroppingMemo(int e, int f, int[][] memo) {
        if (f == 0 || f == 1) {
            return f;
        }
        if (e == 1) {
            return f;
        }
        if (memo[e][f] != -1) {
            return memo[e][f];
        }

        int min = Integer.MAX_VALUE;

        for (int k = 1; k <= f; k++) {
            // egg breaks -> (e-1, k-1); egg survives -> (e, f-k)
            int worst = 1 + Math.max(eggDroppingMemo(e - 1, k - 1, memo),
                                     eggDroppingMemo(e, f - k, memo));
            min = Math.min(min, worst);
        }
        return memo[e][f] = min;
    }

    // ---------- Climbing Stairs ----------
    public int climbStairs(int n) {
        if (n <= 1) return 1;

        int prev = 1; // ways to reach step 0
        int curr = 1; // ways to reach step 1

        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    // ---------- Longest Increasing Subsequence ----------
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;

        if (n == 0) return 0;

        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    // ---------- Palindrome Partitioning (min cuts) ----------
    public static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static int palindromePartition(String s, int i, int j) {
        int[][] memo = new int[s.length()][s.length()];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return palindromePartitionMemo(s, i, j, memo);
    }

    private static int palindromePartitionMemo(String s, int i, int j, int[][] memo) {
        if (i >= j || isPalindrome(s, i, j)) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        int min = Integer.MAX_VALUE;

        for (int k = i; k <= j - 1; k++) {
            int tempAns = palindromePartitionMemo(s, i, k, memo)
                        + palindromePartitionMemo(s, k + 1, j, memo) + 1;
            min = Math.min(min, tempAns);
        }
        return memo[i][j] = min;
    }

    // ---------- Matrix Chain Multiplication ----------
    // Call as Mcm(arr, 1, arr.length - 1)
    public static int Mcm(int[] arr, int i, int j) {
        int[][] memo = new int[arr.length][arr.length];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return mcmMemo(arr, i, j, memo);
    }

    private static int mcmMemo(int[] arr, int i, int j, int[][] memo) {
        if (i >= j) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        int min = Integer.MAX_VALUE;

        for (int k = i; k <= j - 1; k++) {
            int tempAns = mcmMemo(arr, i, k, memo) + mcmMemo(arr, k + 1, j, memo)
                        + arr[i - 1] * arr[k] * arr[j];
            min = Math.min(min, tempAns);
        }
        return memo[i][j] = min;
    }

    public static void main(String[] args) {
        MCM m = new MCM();

        System.out.println("wordBreak leetcode (expect true): "
                + m.wordBreak("leetcode", List.of("leet", "code")));
        System.out.println("wordBreak catsandog (expect false): "
                + m.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
        System.out.println("eggDropping(2,10) (expect 4): " + m.eggDropping(2, 10));
        System.out.println("eggDropping(1,5) (expect 5): " + m.eggDropping(1, 5));
        System.out.println("climbStairs(5) (expect 8): " + m.climbStairs(5));
        System.out.println("LIS (expect 4): "
                + m.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        System.out.println("palindromePartition aab (expect 1): "
                + palindromePartition("aab", 0, 2));
        int[] arr = {40, 20, 30, 10, 30};
        System.out.println("Mcm (expect 26000): " + Mcm(arr, 1, arr.length - 1));
    }
}
