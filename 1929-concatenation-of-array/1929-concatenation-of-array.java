class Solution {
    public int[] getConcatenation(int[] nums) {
      
        int copyarr[] = new int[nums.length];
        int result[] = new int[copyarr.length + nums.length];
        for(int i = 0;i<nums.length;i++){
            copyarr[i] = nums[i];
        }
        for(int j = 0; j<nums.length; j++){
            result[j] = nums[j];
        }
        for(int j = 0; j<copyarr.length; j++){
            result[nums.length + j] = copyarr[j]; 
        }
        return result;
    }
}