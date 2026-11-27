class Solution {
    public  static int searchInsert(int[] arr, int target) {

        int st = 0;
        int end = arr.length-1;

        while(st<=end){
            int pivot = (st+end)/2;

            if(target == arr[pivot]) return pivot;
            else if(target > arr[pivot]){
                 st= pivot+1;
            
                 }
            else {
                end= pivot-1;
               
                }

        }
        return st;


        
    }
     public static void main(String[]args){
        int []arr ={1,2,3,4,5,8,9};
        int target = 7;

       int res =  searchInsert(arr , target);
       System.out.println(res);


     }
}