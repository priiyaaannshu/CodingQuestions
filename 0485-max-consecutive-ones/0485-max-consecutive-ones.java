class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current_count = 0;
        int current_max = 0;
        for(int i = 0; i <nums.length;i++){
            if (nums[i]==1){
                current_count++;
                current_max=Math.max(current_max,current_count);   
            }
            else {
                current_count = 0;
            }
            
        }
        return current_max;
    }
}