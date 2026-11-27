class Solution {
    public int removeDuplicates(int[] nums) {

        int k =0;

        Set<Integer> set = new HashSet<>();

        for(int  i=0 ;i<nums.length;i++){
        
          if(set.add(nums[i])){
            nums[k] = nums[i];
            k++;
          }
        }

        return k;

      


        
    }
}