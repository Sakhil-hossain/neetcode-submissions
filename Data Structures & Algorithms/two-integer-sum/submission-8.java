class Solution {
    public static int[] twoSum(int[] arr, int target) {

        int n =arr.length;
        int sum =0;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                sum=arr[i]+arr[j];
                if(sum==target){
                   return new int[]{i,j};
                }

            }
            
        }
        return new int[]{};
        
    }

    public static void main(String[]args){

        int []arr ={1,2,3,4,5};
        int target =8;

       int []ans =twoSum(arr, target);
       System.out.println(Arrays.toString(ans));
    }
}
