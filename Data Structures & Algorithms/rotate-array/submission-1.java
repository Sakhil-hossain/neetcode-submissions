class Solution {
    public void rotate(int[] nums, int k) {

      int n = nums.length;

      k = k % n;

      isReverse( nums , 0 ,n-1);
      isReverse( nums , 0 ,k-1);
      isReverse( nums , k ,n-1);

    }

    public void isReverse(int[]nums, int st, int end){
        while(st<end){
            int temp =nums[st];
            nums[st]= nums[end];
            nums[end]= temp;
            st++;
            end--;
        }
    }
}