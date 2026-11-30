// class Solution {
//     public boolean isInterleave(String s1, String s2, String s3) {
//         int n = s1.length();
//         int m = s2.length();
//         int l = s3.length();
//         if(n+m != l){
//             return false;
//         }
//         return solve(n , m , l, s1, s2, s3);
//     }

//     public boolean solve(int i, int j, int k,String s1, String s2, String s3){
//         if(i==0 && j==0 && k==0){
//             return true;
//         }
//         boolean first = false;
//         boolean second  = false;
//         if((i>0) && (s1.charAt(i-1) == s3.charAt(k-1))){
//             first = solve(i-1, j, k-1, s1, s2, s3);
//         }
//         if((j>0) && (s2.charAt(j-1) == s3.charAt(k-1))){
//             second = solve(i, j-1, k-1, s1, s2, s3);
//         }
//         return first || second;

//     }
// }

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {

        int n = s1.length();
        int m = s2.length();

        if (n + m != s3.length()) {
            return false;
        }

        int[][] dp = new int[n + 1][m + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(n, m, s1, s2, s3, dp);
    }

    public boolean solve(int i, int j, String s1, String s2,
                         String s3, int[][] dp) {

        if (i == 0 && j == 0) {
            return true;
        }

        if (dp[i][j] != -1) {
            return dp[i][j] == 1;
        }

        int k = i + j;
        boolean first = false;
        boolean second = false;

        if (i > 0 && s1.charAt(i - 1) == s3.charAt(k - 1)) {
            first = solve(i - 1, j, s1, s2, s3, dp);
        }

        if (j > 0 && s2.charAt(j - 1) == s3.charAt(k - 1)) {
            second = solve(i, j - 1, s1, s2, s3, dp);
        }

        dp[i][j] = (first || second) ? 1 : 0;

        return dp[i][j] == 1;
    }
}