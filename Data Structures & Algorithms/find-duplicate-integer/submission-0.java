class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        while(true){
            slow = nums[slow];
            fast = nums[nums[fast]];
            if(slow == fast){
                break;
            } 
        }
        int s = 0;
        while(true){
            s = nums[s];
            slow = nums[slow];
            if(s == slow){
                break;
            }
        }
        return slow;
    }
}
