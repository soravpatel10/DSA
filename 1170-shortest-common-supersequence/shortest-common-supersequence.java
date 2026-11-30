// class Solution {
//     public String shortestCommonSupersequence(String str1, String str2) {
//         int n = str1.length();
//         int m = str2.length();

//         ArrayList<ArrayList<Integer>> dp = new ArrayList<>();

//         for(int i=0; i<=n ; i++){
//             ArrayList<Integer> row = new ArrayList<>();
//             for(int j=0; j<=m; j++){
//                 row.add(0);
//             }
//             dp.add(row);
//         }

//         for(int i=0; i<=n ; i++){
//             dp.get(i).set(0, i);
//         }

//         for(int j=0; j<=m ; j++){
//             dp.get(0,j).get(j, j);
//         }

//         for(int i=1; i<=n ;i++) {
//             for(int j=0; j<=m ; j++){
//                 if(str1.charAt(i-1) == str2.charAt(j-1)){
//                     dp.get(i).set(j , 1 + dp.get(i-1).get(j-1));
//                 }else{
//                     dp.get(i).set(j, 1+ Math.min(dp.get(i-1).get(j), dp.get(i).get(j-1)));
//                 }
//             }
//         }

//         StringBuilder ans = new StringBuilder();
//         int i = n;
//         int j = m;

//         while(i>0 && j>0){
//             if(str1.charAt(i-1)== str2.charAt(j-1)){
//                 ans.append(str1.charAt(i-1));
//                 i--;
//                 j--;
//             }else if(dp.get(i-1).get(j) <= dp.get(i).get(j-1)){
//                 ans.append(str2.charAt(i-1));
//                 i--;
//             }
//             else{
//                 ans.append(str2.get(j-1));
//                 j--;
//             }
//         }

//         while(i>0){
//             ans.append(str1.charAt(i-1));
//             i--;
//         }

//         while(j>0){
//             ans.append(str2.charAt(j-1));
//             j--;
//         }
//         return ans.reverse().toString();


//     }
// }


class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {

        int n = str1.length();
        int m = str2.length();

        ArrayList<ArrayList<Integer>> dp = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j <= m; j++) {
                row.add(0);
            }

            dp.add(row);
        }

        for (int i = 0; i <= n; i++) {
            dp.get(i).set(0, i);
        }

        for (int j = 0; j <= m; j++) {
            dp.get(0).set(j, j);
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp.get(i).set(j, 1 + dp.get(i - 1).get(j - 1));
                } 
                else {
                    dp.get(i).set(j, 1 + Math.min(
                        dp.get(i - 1).get(j),
                        dp.get(i).get(j - 1)
                    ));
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        int i = n;
        int j = m;

        while (i > 0 && j > 0) {

            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                ans.append(str1.charAt(i - 1));
                i--;
                j--;
            }

            else if (dp.get(i - 1).get(j) <= dp.get(i).get(j - 1)) {
                ans.append(str1.charAt(i - 1));
                i--;
            }

            else {
                ans.append(str2.charAt(j - 1));
                j--;
            }
        }

        while (i > 0) {
            ans.append(str1.charAt(i - 1));
            i--;
        }

        while (j > 0) {
            ans.append(str2.charAt(j - 1));
            j--;
        }

        return ans.reverse().toString();
    }
}