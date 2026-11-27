class Solution{
    public static int[] sortArray(int []arr){
        quickSort(arr,0,arr.length-1);
        return arr;
        

    }

    public static void quickSort(int[]arr , int st, int end){
        if(st>=end) return ;

         int i= st;
         int j= end;
         int pivot = arr[st+(end-st)/2];
         
         while(i<=j){

         while(arr[i] < pivot) i++;
         while(arr[j] > pivot) j--;

         if(i <= j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
         }
        }


        if(st < j) quickSort(arr, st ,j);
        if(i <end ) quickSort(arr, i ,end);
    }

    public static void main(String[]args){
        int[] arr = {1,2,5,4,7,8,4,5,2,2};

        sortArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}