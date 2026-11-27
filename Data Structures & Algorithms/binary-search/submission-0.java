class Solution {
    public static  int search(int[] arr, int target) {
        int st= 0;
        int end = arr.length-1;

       
      while(st<=end){
         int pivot = (st+end)/2;
        if(target == arr[pivot]) return pivot;
        else if (target > arr[pivot]) st = pivot+1;
        else end = pivot-1;
        }
       return -1;
    }

    public static void main(String[]args){
        int []arr ={1,2,3,4,5,6,7,8};
        int target =5;
      int res =  search(arr , 5);
      System.out.println(res);
    }
}
