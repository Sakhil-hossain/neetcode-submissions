class Solution {
    public static int majorityElement(int[] nums) {
        int n = nums.length;
         

         for(int i=0;i<n;i++){
            int count =1;
            for(int j=i+1;j<n;j++){
                if(nums[i] == nums[j]){
                    count++;
                    if(count >n/2) return nums[i];

                }

            }
         }
         return nums[0];
        
    }

    public static void main(String[]args){
        int []nums={1,2,3,4,3,5,3,3,3};
        
        int result = majorityElement(nums);

        System.out.println(result);
    }
}