class Solution {
    public static int removeElement(int[] arr, int target) {

        int k =0;
        for(int j=0;j<arr.length;j++){
            if(arr[j] != target){
                arr[k++]= arr[j];
            }

        }
        return k;
    }

    public static void main(String[]args){
        int []arr = {1,2,3,4,2,3,2,5};
        int target =2;
        int result = removeElement(arr, target);
        System.out.println(result);

        // for(int i =0;i<result;i++){
        //     System.out.println(arr[i]);
        // }
        System.out.println(Arrays.toString(arr));

    }
}