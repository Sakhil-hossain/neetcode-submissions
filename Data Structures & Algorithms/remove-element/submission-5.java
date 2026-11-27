class Solution {
    public static int removeElement(int[] arr, int target) {

        int count = 0;
        for(int i =0 ;i<arr.length ;i++){
            if(arr [i] != target){
                arr[count]=arr[i];
                count++;
            }
        }
        return count;

    
    }
}