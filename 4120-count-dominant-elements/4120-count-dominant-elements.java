class Solution {
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        if (n == 1) {
          return 1;
        }
        int dominantCount = 0;
        for (int i = 0; i < n; i++) {
            int neighborSum = 0;
             int neighborCount = 0;
             if (i > 0) {
                 neighborSum += nums[i - 1];
                  neighborCount++;
             }
             if (i < n - 1) {
               neighborSum += nums[i + 1];
               neighborCount++;
             }
               if (nums[i] * neighborCount >= neighborSum) {
                dominantCount++;
             }
        }
        return dominantCount;
    }
}