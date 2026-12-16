// Last updated: 12/16/2026, 2:07:02 PM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3 int sum = 0;
4
5        for (int i = 0; i < k; i++) {
6            sum += nums[i];
7        }
8
9        int maxSum = sum;
10
11
12        for (int i = k; i < nums.length; i++) {
13            sum = sum + nums[i] - nums[i - k];
14            maxSum = Math.max(maxSum, sum);
15        }
16
17        return (double) maxSum / k;
18    }
19}