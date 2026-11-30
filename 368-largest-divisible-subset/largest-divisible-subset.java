// class Solution {
//     public List<Integer> largestDivisibleSubset(int[] nums) {
//         int n = nums.length;
//         Arrays.sort(nums);
//         ArrayList<ArrayList<Integer>> dp =  new ArrayList<>();

//         for(int i = 0; i<n ; i++){
//             ArrayList<Integer> row = new ArrayList<>();
//             for(int j = 0; j<=n; j++){
//                 row.add(-1);
//             }
//             dp.add(row);
//         }

//         return solve(0, -1, nums, dp);
//     }

//     public int solve(int i , int j , int[] nums, ArrayList<ArrayList<Integer>> dp){
        
//         int n = nums.length;
//         if(i >= n){
//             return 0;
//         }

//         if(dp.get(i).get(j+1) != -1){
//             return dp.get(i).get(j+1);
//         }

//         int take = 0;
//         if( j==-1 || nums[i] % nums[j] == 0  || nums[j] % nums[i] == 0){
//             take = nums[i] + solve(i+1, i, nums, dp);
//         }
//         int skip = solve(i+1, j, nums, dp);

//         dp.get(i).set(j+1, Math.max(take, skip));
//         return dp.get(i).get(j+1);
//     }
// }


public class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        int[] count = new int[n];
        int[] pre = new int[n];
        Arrays.sort(nums);
        int max = 0, index = -1;
        for (int i = 0; i < n; i++) {
            count[i] = 1;
            pre[i] = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (nums[i] % nums[j] == 0) {
                    if (1 + count[j] > count[i]) {
                        count[i] = count[j] + 1;
                        pre[i] = j;
                    }
                }
            }
            if (count[i] > max) {
                max = count[i];
                index = i;
            }
        }
        List<Integer> res = new ArrayList<>();
        while (index != -1) {
            res.add(nums[index]);
            index = pre[index];
        }
        return res;
    }
}
