class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int n = nums.length;
        int end = n - 1;
        int answer = Integer.MAX_VALUE;

        if (n == 1)
            return nums[0];

        if (nums[start] < nums[end]) {
            return nums[start];
        }
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] > nums[end]) {
                start = mid + 1;
            }

            if (nums[mid] <= nums[end]) {
                end = mid;
            }
        }
        return nums[start];
    }
}
