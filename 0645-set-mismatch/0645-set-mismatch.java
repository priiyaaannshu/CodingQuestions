class Solution {
    public int[] findErrorNums(int[] nums) {
        int left = 0;
        int sum = 0;
        int right = left+1;
        int prefixsum = 0;
        int diff = 0;
        int duplicate = 0;
        int missing = 0;
        Arrays.sort(nums);
         for(int i = 0;i<nums.length;i++){
            prefixsum = prefixsum + nums[i];
        }
        while(right<nums.length){
            if(nums[right]==nums[left]){
                duplicate = nums[right];
                break;

            }
            left++;
            right++;
        }
        for(int i = 0;i<=nums.length;i++){
            sum = sum + i;
        }
        diff = sum - prefixsum;
        missing = diff + duplicate;

        int result[] = new int[2];

        result[0] = duplicate;
        result [1] = missing;

        return result;

    
    }
}