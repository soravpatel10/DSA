// class Solution {
//     public boolean isMatch(String s, String p) {
//         int n = s.length();
//         int m = p.length();
//         return solve(n, m, s, p);        
//     }

//     public boolean solve(int i , int j, String s, String p){
//         if(i==0 && j==0){
//             return true;
//         }

//         if(j==0){
//             return false;
//         }

//         if(i==0){
//             for(j = 0; j<p.length() ; j++){
//                 if(p.charAt(j) != '*'){
//                     return false;
//                 }
//                 return true;
//             }
//         }

//         if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?' ){
//             return solve(i-1, j-1, s, p);
//         }else if(p.charAt(j-1) == '*'){
//             return solve(i-1,j, s, p) || solve(i,j-1, s, p);
//         }else{
//             return false;
//         }
//     }
// }/

class Solution {
    public boolean isMatch(String s, String p) {

        int n = s.length();
        int m = p.length();

        int[][] dp = new int[n + 1][m + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(n, m, s, p, dp);
    }

    public boolean solve(int i, int j, String s, String p, int[][] dp) {

        if (i == 0 && j == 0) {
            return true;
        }

        if (j == 0) {
            return false;
        }

        if (dp[i][j] != -1) {
            return dp[i][j] == 1;
        }

        if (i == 0) {
            for (int k = 0; k < j; k++) {
                if (p.charAt(k) != '*') {
                    dp[i][j] = 0;
                    return false;
                }
            }

            dp[i][j] = 1;
            return true;
        }

        boolean ans = false;

        if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '?') {
            ans = solve(i - 1, j - 1, s, p, dp);
        }

        else if (p.charAt(j - 1) == '*') {
            ans = solve(i - 1, j, s, p, dp) ||
                  solve(i, j - 1, s, p, dp);
        }

        dp[i][j] = ans ? 1 : 0;

        return ans;
    }
}