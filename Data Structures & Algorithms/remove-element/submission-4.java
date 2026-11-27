class Solution {
    public static int removeElement(int[] arr, int target) {

        int k =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != target){
                arr[k++]= arr[i];
            }

        }
        return k;
    }

    public static void main(String[]args){
        int []arr = {1,2,3,4,2,3,2,5};
        int target =20;
        int result = removeElement(arr, target);
       
        System.out.println(result);
        System.out.println(Arrays.toString(arr));

    }
}