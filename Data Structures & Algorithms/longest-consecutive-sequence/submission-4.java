class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> temp = new HashSet<>();
        for(int num: nums){
            temp.add(num);
        }

        int longest = 0;
        for(int num : temp){
            if(!temp.contains(num-1)){
                int current = num;
                int count = 0;
                while(temp.contains(current)){
                    count++;
                    current++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}
