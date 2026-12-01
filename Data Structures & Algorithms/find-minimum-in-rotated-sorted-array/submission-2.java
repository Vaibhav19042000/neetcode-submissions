class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int n = nums.length;
        int end = n -1;

        if(n == 1) return nums[0];

        if(nums[start] < nums[end]){
            return nums[start];
        }
        while(nums[start] > nums[end]){
            end--;
        }
        return nums[end+1];
    }
}
