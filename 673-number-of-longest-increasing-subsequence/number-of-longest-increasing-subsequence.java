// class Solution {
//     public int findNumberOfLIS(int[] nums) {
//         int n = nums.length;
//         ArrayList<ArrayList<Integer>> dp = new ArrayList<>();

//         for(int i=0; i<n ;i++){
//             ArrayList<Integer> row = new ArrayList<>();
//             for(int j=0; j<=n; j++){
//                 row.add(-1);
//             }
//             dp.add(row);
//         }

//         return solve(0, -1, nums, dp);
//     }

//     public int solve(int i, int j, int[] nums, ArrayList<ArrayList<Integer>> dp){
        
//         int n = nums.length;

//         if(i >= n){
//             return 0;
//         }

//         if(dp.get(i).get(j+1) != -1){
//             return dp.get(i).get(j+1);
//         }

//         int take = 0;
//         if(j == -1 || nums[i] > nums[j]){
//             take = 1 + solve(i+1, i, nums, dp);
//         }

//         int notTake = solve(i+1, j, nums, dp);



//         dp.get(i).set(j+1,take + notTake /* Math.max(take, notTake)); */ );
//         return dp.get(i).get(j+1);
//     }
// }

class Solution {
    public int findNumberOfLIS(int[] nums) {

        int n = nums.length;

        int[] dp = new int[n];
        int[] count = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(count, 1);

        int maxi = 1;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (nums[i] > nums[j]) {

                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        count[i] = count[j];
                    }

                    else if (dp[j] + 1 == dp[i]) {
                        count[i] += count[j];
                    }
                }
            }

            maxi = Math.max(maxi, dp[i]);
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] == maxi) {
                ans += count[i];
            }
        }

        return ans;
    }
}