class Solution {
    public int[] productExceptSelf(int[] arr) {

        int n = arr.length;
       
       int [] prod = new int[n];

       int p =1;

       for(int i =0 ;i<n;i++){
        prod[i] = p;
        p *= arr[i];
       }

       p =1 ;
       for(int i = arr.length-1; i >=0 ;i--){
        prod[i] *= p;
        p *= arr[i];
       }

       return prod;
    }
}