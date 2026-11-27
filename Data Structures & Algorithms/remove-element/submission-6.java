class Solution {
    public static int removeElement(int[] nums, int target) {

        int n = nums.length;

        int count =0;

        for(int i =0 ;i<n;i++){
            if(nums[i] != target){
                nums[count] = nums[i];
                count++;
            }
        }

        return count;

    
    }
}