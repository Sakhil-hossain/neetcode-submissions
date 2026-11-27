class Solution {
    public  static int minSubArrayLen(int target, int[] nums) { 

        int sum = 0;
        int  i = 0;
        int minLength=Integer.MAX_VALUE;

        for(int j=0;j<nums.length;j++){
            sum += nums[j];

            while(sum >= target){

                minLength = Math.min(minLength ,j-i+1 );
                sum -=nums[i];
                i++;
            }
        
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;

        
    } 

    public static void main(String[]args){
        int [] nums = {2,1,5,1,5,3};
        int target = 10;

       int result = minSubArrayLen(target, nums);
       System.out.println(result);
    }
}