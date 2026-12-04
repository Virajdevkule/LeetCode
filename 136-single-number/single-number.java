class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        int j = nums.length-1 ; 
        for(int i = 0 ; i < j ; i+=2){
            if(nums[i] != nums[i+1]){
                return nums[i];                
            }
        }
        return nums[j];
    }
}