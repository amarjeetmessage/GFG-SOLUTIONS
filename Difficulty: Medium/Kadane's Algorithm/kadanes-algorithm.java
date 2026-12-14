// class Solution {
//     int maxSubarraySum(int[] arr) {
//         // Code here
//         int max = Integer.MIN_VALUE;
//         int n = arr.length;
        
//         for(int i = 0;i <n; i++){
//             int sum = arr[i];
//             max = Math.max(max, sum);
//             for(int j = i+1; j<n; j++) {
//                 sum = sum + arr[j];
//                 max = Math.max(max, sum);
//             }
//         }
        
//         return max;
//     }
// }


class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int n = arr.length;
        
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0; i<n; i++){
            // we have two option
            // if sum + currSum >= 0 -> move forward
            sum = sum + arr[i];
            max = Math.max(max, sum);
            // 2. if preSum + currSum < 0 update with 0;
            
            if(sum < 0){
                sum = 0;
            }
        }
        return max;
    }
}
